package util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import modelo.Colecciones.Cuenta;

import java.util.Date;

public class JwtService {


    private static final String SECRET_LOCAL = System.getenv().getOrDefault("JWT_SECRET", "mi_secreto_super_seguro_local");
    private static final String ISSUER_LOCAL = "metamapa-local";
    private static final long EXPIRATION_TIME = 3600000; // 1 hora


    private static final Algorithm algorithmLocal = Algorithm.HMAC256(SECRET_LOCAL);

    public static String createLocalToken(Cuenta cuenta) {
        return JWT.create()
                .withSubject(cuenta.getId().toString())
                .withClaim("nombre_usuario", cuenta.getUser())
                .withClaim("es_admin", cuenta.getEsAdministrador())
                .withIssuer(ISSUER_LOCAL)
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .sign(algorithmLocal);
    }


    public static DecodedJWT validateToken(String token) {
        try {

            DecodedJWT jwtUnverified = JWT.decode(token);
            String issuer = jwtUnverified.getIssuer();

            if (ISSUER_LOCAL.equals(issuer)) {

                JWTVerifier verifier = JWT.require(algorithmLocal)
                        .withIssuer(ISSUER_LOCAL)
                        .build();
                return verifier.verify(token);

            } else {


                Date expiresAt = jwtUnverified.getExpiresAt();
                if (expiresAt != null && expiresAt.before(new Date())) {
                    throw new RuntimeException("Token expirado");
                }

                return jwtUnverified;
            }
        } catch (Exception e) {

            return null;
        }
    }
}