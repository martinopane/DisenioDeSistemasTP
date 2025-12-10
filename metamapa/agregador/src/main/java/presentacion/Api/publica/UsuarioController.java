package presentacion.Api.publica;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import io.javalin.http.UnauthorizedResponse;
import jakarta.persistence.EntityManager;
import modelo.Colecciones.Cuenta;
import modelo.Colecciones.Permiso;
import modelo.Colecciones.Rol;
import persistencia.JPAUtil;

import java.util.*;

public class UsuarioController {

    public static void addRoutes(Javalin app) {
        app.get("/api/me", UsuarioController::obtenerPerfil);
    }

    private static void obtenerPerfil(Context ctx) {

        Cuenta usuarioContexto = ctx.attribute("usuario");

        if (usuarioContexto == null) {
            throw new UnauthorizedResponse("Usuario no autenticado o token inválido");
        }

        EntityManager em = JPAUtil.getEntityManager();

        try {

            Cuenta cuenta = em.find(Cuenta.class, usuarioContexto.getId());

            if (cuenta == null) {
                throw new UnauthorizedResponse("Usuario no encontrado en base de datos");
            }

            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("id", cuenta.getId());
            respuesta.put("username", cuenta.getUser());

            if (cuenta.getContribuyente() != null) {
                respuesta.put("nombre", cuenta.getContribuyente().getNombre());
                respuesta.put("apellido", cuenta.getContribuyente().getApellido());
                respuesta.put("contribuyente_id", cuenta.getContribuyente().getId());
            }

            // Roles
            List<String> roles = new ArrayList<>();
            if (Boolean.TRUE.equals(cuenta.getEsAdministrador())) {
                roles.add("ADMIN");
            }
            if (cuenta.getRoles() != null) {
                for (Rol r : cuenta.getRoles()) {
                    roles.add(r.getNombre());
                }
            }
            respuesta.put("roles", roles);

            // Permisos
            Set<String> permisos = new HashSet<>();
            if (cuenta.getRoles() != null) {
                for (Rol r : cuenta.getRoles()) {
                    if (r.getPermisos() != null) {
                        for (Permiso p : r.getPermisos()) {
                            permisos.add(p.getNombre());
                        }
                    }
                }
            }
            if (Boolean.TRUE.equals(cuenta.getEsAdministrador())) {
                permisos.add("admin.todo");
            }
            respuesta.put("permissions", permisos);

            ctx.json(respuesta);

        } catch (Exception e) {
            e.printStackTrace();
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).json(Map.of("error", e.getMessage()));
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}