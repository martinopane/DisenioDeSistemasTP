package api;

import io.javalin.Javalin;
import io.javalin.http.Context;

public class SolicitudController {

    public static void addRoutes(Javalin app) {

        // Operaciones CRUD sobre las solicitudes de eliminación
        app.get("/solicitudes", SolicitudController::consultarSolicitudes);
        app.get("/solicitudes/{idSolicitudEliminacion}", SolicitudController::consultarSolicitud);
        app.post("/solicitudes", SolicitudController::crearSolicitud);

    }

    private static void consultarSolicitudes(Context ctx) {
        // TODO: Lógica para obtener todas las solicitudes de eliminación
        // Ejemplo de respuesta:
        // ctx.json(/* lista de solicitudes de eliminación */);
    }

    private static void consultarSolicitud(Context ctx) {
        String coleccionId = ctx.pathParam("idSolicitudEliminacion");
        // TODO: Lógica para obtener una solicitud de eliminación específica
    }

    private static void crearSolicitud(Context ctx) {
        // TODO: Lógica para crear una solicitud de eliminación
        ctx.status(201).result("Solicitud de eliminación creada");
    }

}