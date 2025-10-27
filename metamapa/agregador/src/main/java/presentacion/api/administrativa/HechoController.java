package presentacion.api.administrativa;

import io.javalin.Javalin;
import io.javalin.http.Context;
import jakarta.persistence.EntityManager;
import modelo.Colecciones.Cuenta;
import modelo.SolicitudEliminacion.SolicitudEliminacion;
import persistencia.JPAUtil;
import persistencia.RepositorioSolicitudes;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class HechoController {

    public static void addRoutes(Javalin app) {
        // Listar todas las solicitudes (pendientes, aceptadas, etc.)
        app.get("/admin/solicitudes", HechoController::listarSolicitudesHandler);
        // Acciones para aprobar o rechazar una solicitud
        app.post("/admin/solicitudes/{id}/aprobar", HechoController::aprobarSolicitudHandler);
        app.post("/admin/solicitudes/{id}/rechazar", HechoController::rechazarSolicitudHandler);
    }

    /**
     * Lista todas las solicitudes de eliminación.
     */
    private static void listarSolicitudesHandler(Context ctx) {
        RepositorioSolicitudes repo = RepositorioSolicitudes.get();
        List<SolicitudEliminacion> solicitudes = repo.findAll();

        // Convertimos a DTOs (Mapas) para enviar como JSON
        ctx.json(solicitudes.stream()
                .map(SolicitudEliminacion::toMap)
                .collect(Collectors.toList()));
    }

    /**
     * Aprueba una solicitud de eliminación específica.
     */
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

    /**
     * Rechaza una solicitud de eliminación específica.
     */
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