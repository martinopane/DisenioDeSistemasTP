package api;

import io.javalin.Javalin;
import io.javalin.http.Context;

public class HechoController {

    public static void addRoutes(Javalin app) {

        // Operaciones CRUD sobre los hechos
        app.get("/hechos", HechoController::consultarHechosHandler);
        app.get("/hechos/{idHecho}", HechoController::consultarHechoHandler);

        // Agregado: Consultar solicitudes de eliminación de un hecho.
        app.get("/hechos/{idHecho}/solicitudes", HechoController::consultarSolicitudesEliminacionHandler);
        app.get("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::consultarSolicitudEliminacionHandler);
        // Generar una solicitud de eliminación a un hecho
        app.post("/hechos/{idHecho}/solicitudes", HechoController::crearSolicitudEliminacionHandler);
        // Aprobar o denegar una solicitud de eliminación de un hecho.
        app.patch("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::modificarSolicitudEliminacionHandler);
        // Ejemplo de uso: Aprobar o denegar una solicitud de eliminación de un hecho.
        // app.patch("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::modificarSolicitudEliminacionHandler); BODY: { "estado": "aprobada" }
        // app.patch("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::modificarSolicitudEliminacionHandler); BODY: { "estado": "denegada" }

        // Reportar un hecho
        app.post("/hechos/{idHecho}/reportes", HechoController::crearReporteHandler);

    }

    private static void consultarHechosHandler(Context ctx) {
        // TODO: Lógica para obtener todas los hechos

        // Ejemplo de respuesta:
        // ctx.json(/* lista de hechos */);
    }

    private static void consultarHechoHandler(Context ctx) {
        String coleccionId = ctx.pathParam("idHecho");
        // TODO: Lógica para obtener un hecho específico
    }

    private static void consultarSolicitudesEliminacionHandler(Context ctx) {
        String hechoId = ctx.pathParam("idHecho");
        // TODO: Lógica para obtener todas las solicitudes de eliminación de un hecho
        // Ejemplo de respuesta:
        // ctx.json(/* lista de solicitudes de eliminación de un hecho */);
    }

    private static void consultarSolicitudEliminacionHandler(Context ctx) {
        String hechoId = ctx.pathParam("idHecho");
        String solicitudId = ctx.pathParam("idSolicitudEliminacion");
        // TODO: Lógica para obtener una solicitud de eliminación específica
    }

    private static void crearSolicitudEliminacionHandler(Context ctx) {
        String hechoId = ctx.pathParam("idHecho");
        // TODO: Lógica para crear colección
        ctx.status(201).result("Solicitud de eliminación creada");
    }

    private static void modificarSolicitudEliminacionHandler(Context ctx) {
        String hechoId = ctx.pathParam("idHecho");
        String solicitudId = ctx.pathParam("idSolicitudEliminacion");
        // TODO: Lógica para modificar solicitud de eliminación
    }

    private static void crearReporteHandler(Context ctx) {
        String hechoId = ctx.pathParam("idHecho");
        // TODO: Lógica para reportar un hecho
    }

}