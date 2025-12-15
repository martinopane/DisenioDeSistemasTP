package Middlewares;

import com.auth0.jwk.JwkProvider;
import com.auth0.jwk.JwkProviderBuilder;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import io.javalin.http.Context;
import io.javalin.http.ForbiddenResponse;
import io.javalin.http.UnauthorizedResponse;
import java.net.URL;
import java.security.interfaces.RSAPublicKey;
import java.time.LocalDate;
import java.util.concurrent.TimeUnit;
import modelo.Colecciones.Contribuyente;
import modelo.Colecciones.Cuenta;
import persistencia.RepositorioCuentas;
import util.JwtService;

public class AuthMiddleware {

    private static final String KEYCLOAK_HOST = System.getenv("AGREGADOR_KEYCLOAK_HOST");
    private static final String REALM = System.getenv("AGREGADOR_KEYCLOAK_REALM");

    private static final String KEYCLOAK_URL = KEYCLOAK_HOST + "/realms/" + REALM;
    private static JwkProvider jwkProvider;

    static {
        try {
            jwkProvider = new JwkProviderBuilder(new URL(KEYCLOAK_URL + "/protocol/openid-connect/certs"))
                    .cached(10, 24, TimeUnit.HOURS)
                    .build();
        } catch (Exception e) {
            System.err.println("⚠️ [AuthMiddleware] Error iniciando JwkProvider: " + e.getMessage());
        }
    }

    public static void validarToken(Context ctx) {
        validarToken(ctx, false);
    }

    public static void validarTokenOpcional(Context ctx) {
        if (ctx.header("Authorization") != null) {
            try {
                validarToken(ctx, false);
            } catch (Exception e) {
                System.out.println("ℹ️ [AuthMiddleware] Token opcional inválido: " + e.getMessage());
            }
        }
    }

    public void verificarAdmin(Context ctx) {
        validarToken(ctx, true);
    }

    private static void validarToken(Context ctx, boolean requiereAdmin) {
        String header = ctx.header("Authorization");

        if (header == null || !header.startsWith("Bearer ")) {
            System.out.println("❌ [AuthMiddleware] Token faltante o mal formado en: " + ctx.path());
            throw new UnauthorizedResponse("Token faltante o formato inválido");
        }

        String token = header.substring(7);

        try {
            DecodedJWT jwt = JWT.decode(token);
            String issuer = jwt.getIssuer();

            if ("metamapa-local".equals(issuer)) {
                // --- CASO 1: TOKEN LOCAL (ADMIN) ---
                DecodedJWT validLocal = util.JwtService.validateToken(token);
                if (validLocal == null) {
                    System.out.println("❌ [AuthMiddleware] Token local inválido.");
                    throw new Exception("Firma del token local inválida o expirada.");
                }

                Long id = Long.parseLong(validLocal.getSubject());
                Cuenta cuenta = RepositorioCuentas.getInstancia().buscarPorId(id);

                if (cuenta == null) {
                    System.out.println("❌ [AuthMiddleware] ID Usuario " + id + " no encontrado.");
                    throw new UnauthorizedResponse("Usuario local no encontrado.");
                }

                // --- CORRECCIÓN: AUTOCURACIÓN DE CONTRIBUYENTE ---
                // Si el Admin existe pero no tiene contribuyente (ej: base vieja), lo creamos ahora.
                if (cuenta.getContribuyente() == null) {
                    System.out.println("🔧 [AuthMiddleware] Reparando Admin sin perfil de contribuyente...");
                    Contribuyente c = new Contribuyente();
                    c.setNombre("Administrador");
                    c.setApellido("Local");
                    c.setFechaNacimiento(LocalDate.of(2000, 1, 1));

                    cuenta.setContribuyente(c);
                    RepositorioCuentas.getInstancia().actualizar(cuenta);
                    System.out.println("✅ [AuthMiddleware] Perfil de contribuyente creado para Admin.");
                }
                // -------------------------------------------------

                if (requiereAdmin && !Boolean.TRUE.equals(cuenta.getEsAdministrador())) {
                    throw new ForbiddenResponse("Usuario local sin permisos de Administrador.");
                }

                ctx.attribute("usuario", cuenta);

            } else {
                // --- CASO 2: TOKEN KEYCLOAK ---
                if (jwkProvider == null) {
                    throw new Exception("Proveedor Keycloak no disponible.");
                }

                RSAPublicKey publicKey = (RSAPublicKey) jwkProvider.get(jwt.getKeyId()).getPublicKey();
                Algorithm algorithm = Algorithm.RSA256(publicKey, null);

                JWTVerifier verifier = JWT.require(algorithm).acceptLeeway(60).build();
                verifier.verify(token);

                String keycloakId = jwt.getSubject();
                Cuenta cuenta = RepositorioCuentas.getInstancia().buscarPorKeycloakId(keycloakId);

                // Auto-provisioning (JIT)
                if (cuenta == null) {
                    cuenta = new Cuenta();
                    cuenta.setKeycloakId(keycloakId);
                    String email = jwt.getClaim("email").asString();
                    String username = jwt.getClaim("preferred_username").asString();
                    String givenName = jwt.getClaim("given_name").asString();
                    String familyName = jwt.getClaim("family_name").asString();

                    cuenta.setEmail(email);
                    cuenta.setUser(username != null ? username : "user_" + keycloakId.substring(0,8));

                    Contribuyente nuevoContribuyente = new Contribuyente();
                    nuevoContribuyente.setNombre(givenName != null ? givenName : "Usuario");
                    nuevoContribuyente.setApellido(familyName != null ? familyName : "Keycloak");
                    nuevoContribuyente.setFechaNacimiento(LocalDate.of(2000, 1, 1));

                    cuenta.setContribuyente(nuevoContribuyente);

                    RepositorioCuentas.getInstancia().actualizar(cuenta);
                }

                if (requiereAdmin && !Boolean.TRUE.equals(cuenta.getEsAdministrador())) {
                    throw new ForbiddenResponse("Usuario Keycloak sin rol de Admin.");
                }

                ctx.attribute("usuario", cuenta);
            }

        } catch (Exception e) {
            System.out.println("❌ [AuthMiddleware] Error Auth: " + e.getMessage());
            throw new UnauthorizedResponse("Autenticación fallida: " + e.getMessage());
        }
    }
}