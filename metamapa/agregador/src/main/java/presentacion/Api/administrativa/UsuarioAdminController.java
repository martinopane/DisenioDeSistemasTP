package presentacion.Api.administrativa;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import modelo.Colecciones.Cuenta;
import persistencia.RepositorioCuentas;

import java.util.List;
import java.util.Map;
import java.util.HashMap; // Importante
import java.util.stream.Collectors;

public class UsuarioAdminController {

    public static void addRoutes(Javalin app) {
        app.get("/admin/usuarios", UsuarioAdminController::listarUsuarios);
        app.patch("/admin/usuarios/{id}/rol-admin", UsuarioAdminController::cambiarRolAdmin);
    }

    private static void listarUsuarios(Context ctx) {
        List<Cuenta> cuentas = RepositorioCuentas.getInstancia().listarTodas();

        List<Map<String, Object>> respuesta = cuentas.stream().map(c -> {

            Map<String, Object> map = new HashMap<>();
            map.put("id", c.getId());
            map.put("usuario", c.getUser());
            map.put("email", c.getEmail() != null ? c.getEmail() : "");
            map.put("esAdmin", c.getEsAdministrador());

            String nombreCompleto = "N/A";
            if (c.getContribuyente() != null) {
                nombreCompleto = c.getContribuyente().getNombre() + " " + c.getContribuyente().getApellido();
            }
            map.put("nombreCompleto", nombreCompleto);

            return map;
        }).collect(Collectors.toList());

        ctx.json(respuesta);
    }

    private static void cambiarRolAdmin(Context ctx) {
        try {
            Long id = Long.parseLong(ctx.pathParam("id"));
            Map<String, Boolean> body = ctx.bodyAsClass(Map.class);
            Boolean esAdmin = body.get("esAdmin");

            RepositorioCuentas repo = RepositorioCuentas.getInstancia();

            Cuenta cuenta = repo.buscarPorId(id);

            if (cuenta == null) {
                ctx.status(HttpStatus.NOT_FOUND).result("Usuario no encontrado");
                return;
            }

            cuenta.setEsAdministrador(esAdmin);
            repo.actualizar(cuenta);

            ctx.status(HttpStatus.OK).json(Map.of("mensaje", "Rol actualizado correctamente"));

        } catch (Exception e) {
            e.printStackTrace();
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).result("Error al cambiar rol");
        }
    }
}