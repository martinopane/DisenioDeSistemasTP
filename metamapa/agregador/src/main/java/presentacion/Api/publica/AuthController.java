package presentacion.Api.publica;

import io.javalin.Javalin;
import io.javalin.http.Context;
import modelo.Colecciones.Cuenta;
import persistencia.RepositorioCuentas;

import util.JwtService;
import util.SeguridadUtils;
import java.util.Map; // <--- IMPORTANTE

public class AuthController {
    private RepositorioCuentas repo = RepositorioCuentas.getInstancia();

    public void addRoutes(Javalin app) {
        app.post("/api/auth/login-local", ctx -> this.loginLocal(ctx));
        app.post("/api/auth/sincronizar-keycloak", ctx -> this.sincronizarKeycloak(ctx));

        app.post("/api/auth/recuperar-password", ctx -> this.solicitarRecuperacion(ctx));
    }

    public void solicitarRecuperacion(Context ctx) {
        Map<String, String> body = ctx.bodyAsClass(Map.class);
        String email = body.get("email");

        if (email == null || email.trim().isEmpty()) {
            ctx.status(400).result("El email es requerido");
            return;
        }

        Cuenta cuenta = repo.buscarPorEmail(email);

        /*
        if (cuenta != null) {

            System.out.println("\n================================================");
            System.out.println("📧 SIMULACIÓN EMAIL - RECUPERACIÓN DE CONTRASEÑA");
            System.out.println("------------------------------------------------");
            System.out.println("Para: " + cuenta.getEmail());
            System.out.println("Usuario: " + cuenta.getUser());
            System.out.println("Mensaje: Hola! Haz clic aquí para restablecer tu contraseña:");
            System.out.println("LINK: http://localhost:5173/reset-password-demo?token=simulado123");
            System.out.println("================================================\n");
        }

         */


        ctx.json(Map.of(
                "success", true,
                "mensaje", "Si el correo está registrado, recibirás instrucciones en breve."
        ));
    }
    // -------------------

    public void loginLocal(Context ctx) {

        LoginRequest body = ctx.bodyAsClass(LoginRequest.class);

        if (body.usuario == null || body.password == null) {
            ctx.status(400).result("Datos incompletos");
            return;
        }

        Cuenta cuenta = repo.buscarPorNombre(body.usuario);

        if (cuenta != null && cuenta.tienePasswordLocal()) {
            String hash = SeguridadUtils.hashPassword(body.password);
            if (hash.equals(cuenta.getPasswordHash())) {

                String token = JwtService.createLocalToken(cuenta);
                boolean esAdminReal = Boolean.TRUE.equals(cuenta.getEsAdministrador());
                boolean perfilCompleto = cuenta.getContribuyente() != null;

                ctx.json(new LoginResponse(
                        "Login exitoso",
                        true,
                        esAdminReal,
                        cuenta.getUser(),
                        cuenta.getEmail(),
                        token,
                        perfilCompleto
                ));
                return;
            }
        }
        ctx.status(401).result("Credenciales inválidas");
    }

    public void sincronizarKeycloak(Context ctx) {

        KeycloakLoginRequest body = ctx.bodyAsClass(KeycloakLoginRequest.class);
        Cuenta cuenta = repo.buscarPorKeycloakId(body.keycloakId);

        if (cuenta == null) {
            cuenta = new Cuenta();
            cuenta.setKeycloakId(body.keycloakId);
            cuenta.setUser(body.username);
            cuenta.setEmail(body.email);
            repo.actualizar(cuenta);
        }

        boolean perfilCompleto = cuenta.getContribuyente() != null;

        ctx.json(new LoginResponse(
                "Sincronizado",
                true,
                cuenta.getEsAdministrador(),
                cuenta.getUser(),
                cuenta.getEmail(),
                null,
                perfilCompleto
        ));
    }

    private static class LoginRequest { public String usuario; public String password; }
    private static class KeycloakLoginRequest { public String keycloakId; public String username; public String email; }

    private static class LoginResponse {
        public String mensaje;
        public boolean success;
        public boolean esAdmin;
        public String usuario;
        public String email;
        public String token;
        public boolean perfilCompleto;

        public LoginResponse(String m, boolean s, boolean a, String u, String e, String t, boolean pc) {
            mensaje = m;
            success = s;
            esAdmin = a;
            usuario = u;
            email = e;
            token = t;
            perfilCompleto = pc;
        }
    }
}