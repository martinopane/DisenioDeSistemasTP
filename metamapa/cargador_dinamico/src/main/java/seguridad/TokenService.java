package seguridad;

import com.auth0.jwt.JWT;
import com.auth0.jwt.interfaces.DecodedJWT;
import io.javalin.http.Context;
import io.javalin.http.UnauthorizedResponse;

public class TokenService {

    /**
     * Intenta obtener el USERNAME del token.
     * Retorna NULL si no hay token (usuario anónimo).
     */
    public static String obtenerUsuarioDeContexto(Context ctx) {
        String header = ctx.header("Authorization");

        if (header == null || !header.startsWith("Bearer ")) {
            return null;
        }

        String token = header.substring(7);

        try {
            DecodedJWT jwt = JWT.decode(token);
            // Usamos 'preferred_username' que es el estándar de Keycloak para el usuario
            return jwt.getClaim("preferred_username").asString();
        } catch (Exception e) {
            throw new UnauthorizedResponse("Token inválido: " + e.getMessage());
        }
    }
}