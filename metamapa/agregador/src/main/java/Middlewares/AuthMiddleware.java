package middlewares;

import com.auth0.jwk.Jwk;
import com.auth0.jwk.JwkProvider;
import com.auth0.jwk.UrlJwkProvider;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import io.javalin.http.Context;
import io.javalin.http.HandlerType;
import io.javalin.http.UnauthorizedResponse;

import java.net.URL;
import java.security.interfaces.RSAPublicKey;
import java.util.List;
import java.util.Map;
import java.util.Collections;

public class AuthMiddleware {

    private static final String JWKS_URL = "http://keycloak:8080/realms/metamapa/protocol/openid-connect/certs";
    private static JwkProvider provider;

    // Singleton del Provider con reintento (del paso anterior)
    private static JwkProvider getProvider() {
        if (provider == null) {
            try {
                provider = new UrlJwkProvider(new URL(JWKS_URL));
            } catch (Exception e) {
                System.err.println("❌ Error init JWK Provider: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return provider;
    }


    public static void validarToken(Context ctx) {
        processToken(ctx, true); // true = obligatorio
    }

     public static void validarTokenOpcional(Context ctx) {
        processToken(ctx, false);
    }


    private static void processToken(Context ctx, boolean isMandatory) {
        if (ctx.method().equals(HandlerType.OPTIONS)) return;

        String header = ctx.header("Authorization");

        // Si es opcional y no hay header, salimos sin error (dejamos pasar como anónimo)
        if (header == null || !header.startsWith("Bearer ")) {
            if (isMandatory) {
                System.out.println("⚠️ Token faltante en ruta protegida: " + ctx.path());
                throw new UnauthorizedResponse("Token faltante");
            }
            return; // Dejar pasar sin cargar usuario
        }

        String token = header.substring(7);

        try {
            DecodedJWT jwt = JWT.decode(token);
            JwkProvider jwkProvider = getProvider();

            if (jwkProvider == null) throw new Exception("Keycloak no disponible");

            Jwk jwk = jwkProvider.get(jwt.getKeyId());
            Algorithm algorithm = Algorithm.RSA256((RSAPublicKey) jwk.getPublicKey(), null);
            algorithm.verify(jwt);

            // Inyectar datos
            ctx.attribute("keycloak_id", jwt.getSubject());
            ctx.attribute("username", jwt.getClaim("preferred_username").asString());
            ctx.attribute("email", jwt.getClaim("email").asString());
            ctx.attribute("given_name", jwt.getClaim("given_name").asString());
            ctx.attribute("family_name", jwt.getClaim("family_name").asString());

            // Roles
            Map<String, Object> realmAccess = jwt.getClaim("realm_access").asMap();
            if (realmAccess != null && realmAccess.containsKey("roles")) {
                ctx.attribute("keycloak_roles", (List<String>) realmAccess.get("roles"));
            }

        } catch (Exception e) {
            System.err.println("❌ Token inválido: " + e.getMessage());
            // Si mandó token pero está mal, SIEMPRE fallamos (para avisar al frontend)
            throw new UnauthorizedResponse("Token inválido: " + e.getMessage());
        }
    }
}