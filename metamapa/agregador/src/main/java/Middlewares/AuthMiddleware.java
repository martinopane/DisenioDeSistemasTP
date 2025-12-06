package middlewares;

import com.auth0.jwk.Jwk;
import com.auth0.jwk.JwkProvider;
import com.auth0.jwk.UrlJwkProvider;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import io.javalin.http.Context;
import io.javalin.http.HandlerType; // Importar esto
import io.javalin.http.UnauthorizedResponse;
import java.net.URL;
import java.security.interfaces.RSAPublicKey;
import java.util.List;
import java.util.Map;
import java.util.Collections;

public class AuthMiddleware {

    // ... (configuración estática igual que antes) ...
    private static final String JWKS_URL = "http://keycloak:8080/realms/metamapa/protocol/openid-connect/certs";
    private static JwkProvider provider;

    static {
        try {
            provider = new UrlJwkProvider(new URL(JWKS_URL));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void validarToken(Context ctx) {
        // === CORRECCIÓN CORS: Permitir OPTIONS sin autenticación ===
        if (ctx.method().equals(HandlerType.OPTIONS)) {
            return; // Dejar pasar, el handler de OPTIONS en Main.java responderá 200
        }
        // ===========================================================

        String header = ctx.header("Authorization");
        if (header == null || !header.startsWith("Bearer ")) {
            throw new UnauthorizedResponse("Token faltante");
        }

        String token = header.substring(7);

        try {
            DecodedJWT jwt = JWT.decode(token);
            Jwk jwk = provider.get(jwt.getKeyId());
            Algorithm algorithm = Algorithm.RSA256((RSAPublicKey) jwk.getPublicKey(), null);
            algorithm.verify(jwt);

            // --- DATOS BÁSICOS ---
            ctx.attribute("keycloak_id", jwt.getSubject());
            ctx.attribute("username", jwt.getClaim("preferred_username").asString());
            ctx.attribute("email", jwt.getClaim("email").asString());
            ctx.attribute("given_name", jwt.getClaim("given_name").asString());
            ctx.attribute("family_name", jwt.getClaim("family_name").asString());

            // --- EXTRAER ROLES ---
            Map<String, Object> realmAccess = jwt.getClaim("realm_access").asMap();
            List<String> keycloakRoles = Collections.emptyList();

            if (realmAccess != null && realmAccess.containsKey("roles")) {
                keycloakRoles = (List<String>) realmAccess.get("roles");
            }

            ctx.attribute("keycloak_roles", keycloakRoles);

        } catch (Exception e) {
            throw new UnauthorizedResponse("Token inválido: " + e.getMessage());
        }
    }
}