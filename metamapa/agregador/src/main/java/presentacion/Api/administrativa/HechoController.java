package presentacion.Api.administrativa;

import io.javalin.Javalin;
import io.javalin.http.Context;
import jakarta.persistence.EntityManager;
import kong.unirest.HttpStatus;
import modelo.Colecciones.Cuenta;
import modelo.Colecciones.EstadoHecho;
import modelo.Colecciones.Hecho;
import modelo.SolicitudEliminacion.SolicitudEliminacion;
import persistencia.JPAUtil;
import persistencia.RepositorioHechos;
import persistencia.RepositorioSolicitudes;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class HechoController {

    public static void addRoutes(Javalin app) {
        // Listar todas las solicitudes (pendientes, aceptadas, etc.)
        app.get("/admin/solicitudes", HechoController::listarSolicitudesHandler);
        app.get("/hechos/pendientes", HechoController::listarPendientesHandler);
        // Acciones para aprobar o rechazar una solicitud
        app.post("/admin/solicitudes/{id}/aprobar", HechoController::aprobarSolicitudHandler);
        app.post("/admin/solicitudes/{id}/rechazar", HechoController::rechazarSolicitudHandler);
        app.post("/hechos/{id}/revision", HechoController::revisarHechoHandler);


    }


    private static void listarSolicitudesHandler(Context ctx) {

        System.out.println(">>> Petición GET /admin/solicitudes recibida <<<");
        RepositorioSolicitudes repo = RepositorioSolicitudes.get();
        List<SolicitudEliminacion> solicitudes = repo.findAll();


        ctx.json(solicitudes.stream()
                .map(SolicitudEliminacion::toMap)
                .collect(Collectors.toList()));
    }

    private static void listarPendientesHandler(Context ctx) {
        List<Hecho> pendientes = RepositorioHechos.getInstancia().buscarPendientes();
        ctx.json(pendientes);
    }

    private static void revisarHechoHandler(Context ctx) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Long idHecho = Long.parseLong(ctx.pathParam("id"));
            Map<String, String> body = ctx.bodyAsClass(Map.class);

            String accion = body.get("accion"); // APROBAR, RECHAZAR, SUGERIR
            String comentario = body.get("comentario");

            em.getTransaction().begin();
            Hecho hecho = em.find(Hecho.class, idHecho);

            if (hecho == null) {
                ctx.status(HttpStatus.NOT_FOUND).result("Hecho no encontrado");
                em.getTransaction().rollback();
                return;
            }

            // Aplicar la decisión del admin
            switch (accion) {
                case "APROBAR":
                    hecho.setEstado(EstadoHecho.ACEPTADA);
                    // Si se aprueba, borramos comentarios viejos para limpiar
                    hecho.setComentarioRevision(null);
                    break;
                case "RECHAZAR":
                    hecho.setEstado(EstadoHecho.RECHAZADA);
                    hecho.setComentarioRevision(comentario);
                    break;
                case "SUGERIR":
                    hecho.setEstado(EstadoHecho.ACEPTADA_CON_SUGERENCIA);
                    hecho.setComentarioRevision(comentario);
                    break;
                default:
                    ctx.status(HttpStatus.BAD_REQUEST).result("Acción inválida");
                    em.getTransaction().rollback();
                    return;
            }

            em.merge(hecho);
            em.getTransaction().commit();
            ctx.status(HttpStatus.OK).json(hecho);

        } catch (Exception e) {
            if(em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).result("Error interno");
        } finally {
            em.close();
        }
    }
    private static void aprobarSolicitudHandler(Context ctx) {
        Long id = ctx.pathParamAsClass("id", Long.class).get();
        RepositorioSolicitudes repo = RepositorioSolicitudes.get();
        Optional<SolicitudEliminacion> solOpt = repo.obtenerPorId(id);

        if (solOpt.isEmpty()) {
            ctx.status(404).json("Solicitud no encontrada");
            return;
        }

        SolicitudEliminacion solicitud = solOpt.get();
        Cuenta admin = obtenerAdminDesdeBody(ctx);
        if (admin == null) {
            return; // El método obtenerAdminDesdeBody ya maneja la respuesta de error
        }
        solicitud.aceptar(admin);

        // 2. Persistimos el cambio de estado
        repo.actualizar(solicitud);

        ctx.status(200).json(solicitud.toMap());
    }

    private static void rechazarSolicitudHandler(Context ctx) {
        Long id = ctx.pathParamAsClass("id", Long.class).get();
        RepositorioSolicitudes repo = RepositorioSolicitudes.get();
        Optional<SolicitudEliminacion> solOpt = repo.obtenerPorId(id);

        if (solOpt.isEmpty()) {
            ctx.status(404).json("Solicitud no encontrada");
            return;
        }

        SolicitudEliminacion solicitud = solOpt.get();

        Cuenta admin = obtenerAdminDesdeBody(ctx);
        if (admin == null) {
            return;
        }

        // 1. Llamamos a la lógica de negocio (Modelo)
        solicitud.rechazar(admin);

        // 2. Persistimos el cambio de estado
        repo.actualizar(solicitud);

        ctx.status(200).json(solicitud.toMap());
    }

    private static Cuenta obtenerAdminDesdeBody(Context ctx) {
        Map<String, Object> body = ctx.bodyAsClass(Map.class);
        Integer idAdminInt = (Integer) body.get("id_admin");

        if (idAdminInt == null) {
            ctx.status(400).json("Error: 'id_admin' (Integer) es requerido en el body");
            return null;
        }

        EntityManager em = JPAUtil.getEntityManager();
        Cuenta admin;
        try {
            admin = em.find(Cuenta.class, idAdminInt.longValue());
        } finally {
            em.close();
        }

        if (admin == null || !admin.getEsAdministrador()) {
            ctx.status(403).json("Error: Usuario no es un administrador válido");
            return null;
        }
        return admin;
    }
}