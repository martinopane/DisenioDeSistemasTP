package presentacion.Api.administrativa;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import jakarta.persistence.EntityManager;
import modelo.Colecciones.Contribuyente;
import modelo.Colecciones.Cuenta;
import modelo.Colecciones.Rol;
import persistencia.JPAUtil;
import persistencia.RepositorioCuentas;
import util.KeycloakAdminClient;
import util.SeguridadUtils;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

public class UsuarioAdminController {

    private static RepositorioCuentas repo = RepositorioCuentas.getInstancia();
 

    public static void addRoutes(Javalin app) {

        System.out.println("🚀 [DEBUG] Cargando rutas de UsuarioAdminController (incluye POST /admin/usuarios)");
        app.get("/admin/usuarios", UsuarioAdminController::listarUsuarios);
        app.post("/admin/usuarios", UsuarioAdminController::crearUsuario);
        app.patch("/admin/usuarios/{id}/rol-admin", UsuarioAdminController::cambiarRolAdmin);
        app.delete("/admin/usuarios/{id}", UsuarioAdminController::eliminarUsuario);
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
            Object edad = "N/A";

            if (c.getContribuyente() != null) {
                nombreCompleto = c.getContribuyente().getNombre() + " " + c.getContribuyente().getApellido();

                edad = c.getContribuyente().calcularEdad() + " años";
            }

            map.put("nombreCompleto", nombreCompleto);
            map.put("edad", edad);

            return map;
        }).collect(Collectors.toList());

        ctx.json(respuesta);
    }



    private static void cambiarRolAdmin(Context ctx) {
        Long id = Long.parseLong(ctx.pathParam("id"));
        Boolean hacerAdmin = ctx.bodyAsClass(BodyRol.class).esAdmin;


        Cuenta cuentaLogueada = ctx.attribute("usuario");
        Long idLogueado = (cuentaLogueada != null) ? cuentaLogueada.getId() : -1L;

        if (id.equals(idLogueado) && !hacerAdmin) {
            ctx.status(400).result("No puedes quitarte el rol de administrador a ti mismo.");
            return;
        }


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




    private static void crearUsuario(Context ctx) {
        NuevoUsuarioDTO body = ctx.bodyAsClass(NuevoUsuarioDTO.class);


        if (body.usuario == null || body.password == null) {
            ctx.status(400).result("Usuario y contraseña son obligatorios");
            return;
        }

        if (repo.buscarPorNombre(body.usuario) != null) {
            ctx.status(409).result("El nombre de usuario ya existe");
            return;
        }

        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();


            Contribuyente c = new Contribuyente();
            c.setNombre(body.nombre != null && !body.nombre.isEmpty() ? body.nombre : body.usuario);
            c.setApellido(body.apellido != null && !body.apellido.isEmpty() ? body.apellido : "Local");


            if (body.fechaNacimiento != null && !body.fechaNacimiento.isEmpty()) {
                try {
                    c.setFechaNacimiento(LocalDate.parse(body.fechaNacimiento));
                } catch (DateTimeParseException e) {
                    em.getTransaction().rollback();
                    ctx.status(400).result("Formato de fecha inválido (use YYYY-MM-DD)");
                    return;
                }
            } else {
                c.setFechaNacimiento(LocalDate.of(2000, 1, 1));
            }


            em.persist(c);

            Cuenta nuevaCuenta = new Cuenta();
            nuevaCuenta.setUser(body.usuario);
            nuevaCuenta.setEmail(body.email);
            nuevaCuenta.setPasswordHash(SeguridadUtils.hashPassword(body.password));
            nuevaCuenta.setContribuyente(c);
            nuevaCuenta.setEsAdministrador(body.esAdmin);


            if (Boolean.TRUE.equals(body.esAdmin)) {
                Rol rolAdmin = em.createQuery("SELECT r FROM Rol r WHERE r.nombre = 'ADMIN'", Rol.class)
                        .getResultStream().findFirst().orElse(null);

                if (rolAdmin != null) {
                    nuevaCuenta.agregarRol(rolAdmin);
                }
            }

            em.persist(nuevaCuenta);
            em.getTransaction().commit();

            ctx.status(201).json(new UsuarioDTO(nuevaCuenta));

        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
            ctx.status(500).result("Error creando usuario: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    private static void eliminarUsuario(Context ctx) {
        Long id;
        try {
            id = Long.parseLong(ctx.pathParam("id"));
        } catch (NumberFormatException e) {
            ctx.status(HttpStatus.BAD_REQUEST).result("ID inválido");
            return;
        }

        Cuenta cuentaLogueada = ctx.attribute("usuario");
        Long idLogueado = (cuentaLogueada != null) ? cuentaLogueada.getId() : -1L;

        if (id.equals(idLogueado)) {
            ctx.status(400).result("No puedes eliminar tu propia cuenta mientras estás logueado.");
            return;
        }


        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Cuenta cuenta = em.find(Cuenta.class, id);

            if (cuenta == null) {
                em.getTransaction().rollback();
                ctx.status(HttpStatus.NOT_FOUND).result("Usuario no encontrado");
                return;
            }

            if (cuenta.getKeycloakId() != null && !cuenta.getKeycloakId().isEmpty()) {
                boolean keycloakBorrado = KeycloakAdminClient.eliminarUsuarioKeycloak(cuenta.getKeycloakId());
                if (!keycloakBorrado) {
                    System.err.println("⚠️ Advertencia: No se pudo borrar de Keycloak (o no existía).");
                }
            }

            em.createQuery("UPDATE SolicitudEliminacion s SET s.resueltoPor = null WHERE s.resueltoPor.id = :idCuenta")
                    .setParameter("idCuenta", id)
                    .executeUpdate();

            em.createQuery("DELETE FROM SolicitudEliminacion s WHERE s.solicitante.id = :idCuenta")
                    .setParameter("idCuenta", id)
                    .executeUpdate();

            if (cuenta.getContribuyente() != null) {
                Long idContribuyente = cuenta.getContribuyente().getId();

                em.createQuery("UPDATE Hecho h SET h.contribuyente = null WHERE h.contribuyente.id = :idContribuyente")
                        .setParameter("idContribuyente", idContribuyente)
                        .executeUpdate();
            }

            cuenta.getRoles().clear();
            em.merge(cuenta);
            em.flush();

            em.remove(cuenta);
            em.getTransaction().commit();

            ctx.status(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).json(Map.of("error", "Error interno: " + e.getMessage()));
        } finally {
            em.close();
        }
    }

}