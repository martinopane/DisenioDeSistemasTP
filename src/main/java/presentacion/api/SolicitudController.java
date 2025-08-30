package api;

import io.javalin.Javalin;
import io.javalin.http.Context;

public class SolicitudController {

    public static void addRoutes(Javalin app) {

        // Operaciones CRUD sobre las solicitudes de eliminación
        app.get("/solicitudes", SolicitudController::consultarSolicitudesHandler);
        app.get("/solicitudes/{idSolicitudEliminacion}", SolicitudController::consultarSolicitudHandler);
        app.post("/solicitudes", SolicitudController::crearSolicitudHandler);

    }

    private static void consultarSolicitudesHandler(Context ctx) {
        // TODO: Lógica para obtener todas las solicitudes de eliminación
        // Ejemplo de respuesta:
        // ctx.json(/* lista de solicitudes de eliminación */);
    }

    private static void consultarSolicitudHandler(Context ctx) {
        String coleccionId = ctx.pathParam("idSolicitudEliminacion");
        // TODO: Lógica para obtener una solicitud de eliminación específica
    }

    private static void crearSolicitudHandler(Context ctx) {
        // TODO: Lógica para crear una solicitud de eliminación
        ctx.status(201).result("Solicitud de eliminación creada");
    }

}