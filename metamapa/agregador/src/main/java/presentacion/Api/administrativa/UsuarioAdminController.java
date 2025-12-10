package presentacion.Api.administrativa;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import modelo.Colecciones.Cuenta;
import modelo.Colecciones.Rol;
import persistencia.RepositorioCuentas;

import java.util.List;
import java.util.Map;
import java.util.HashMap; // Importante
import java.util.stream.Collectors;

public class UsuarioAdminController {

    private static RepositorioCuentas repo = RepositorioCuentas.getInstancia();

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
        Long id = Long.parseLong(ctx.pathParam("id"));
        Boolean hacerAdmin = ctx.bodyAsClass(BodyRol.class).esAdmin;

        Cuenta cuenta = repo.buscarPorId(id);
        if (cuenta == null) {
            ctx.status(404).result("Usuario no encontrado");
            return;
        }

        Rol rolAdmin = repo.buscarRolPorNombre("ADMIN");
        if (rolAdmin == null) {
            ctx.status(500).result("Error interno: Rol ADMIN no existe en BD");
            return;
        }

        boolean yaEsAdmin = cuenta.getRoles().stream()
                .anyMatch(r -> r.getNombre().equals("ADMIN"));

        if (hacerAdmin && !yaEsAdmin) {
            cuenta.agregarRol(rolAdmin);
        } else if (!hacerAdmin && yaEsAdmin) {

            cuenta.getRoles().removeIf(r -> r.getNombre().equals("ADMIN"));
        }

        cuenta.setEsAdministrador(hacerAdmin);

        repo.actualizar(cuenta);
        ctx.json(new UsuarioDTO(cuenta));
    }
    private static class BodyRol {
        public Boolean esAdmin;
    }

}