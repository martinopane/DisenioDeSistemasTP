package api;

import io.javalin.Javalin;
import io.javalin.http.Context;

public class HechoController {

    public static void addRoutes(Javalin app) {

        // Operaciones CRUD sobre los hechos
        app.get("/hechos", HechoController::consultarHechos);
        app.get("/hechos/{idHecho}", HechoController::consultarHecho);

        // Agregado: Consultar solicitudes de eliminación de un hecho.
        app.get("/hechos/{idHecho}/solicitudes", HechoController::consultarSolicitudesEliminacion);
        app.get("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::consultarSolicitudEliminacion);
        // Generar una solicitud de eliminación a un hecho
        app.post("/hechos/{idHecho}/solicitudes", HechoController::crearSolicitudEliminacion);
        // Aprobar o denegar una solicitud de eliminación de un hecho.
        app.patch("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::modificarSolicitudEliminacion);
        // Ejemplo de uso: Aprobar o denegar una solicitud de eliminación de un hecho.
        // app.patch("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::modificarSolicitudEliminacion); BODY: { "estado": "aprobada" }
        // app.patch("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::modificarSolicitudEliminacion); BODY: { "estado": "denegada" }

        // Reportar un hecho
        app.post("/hechos/{idHecho}/reportes", HechoController::crearReporte);

    }

    private static void consultarHechos(Context ctx) {
        // TODO: Lógica para obtener todas los hechos

        // Ejemplo de respuesta:
        // ctx.json(/* lista de hechos */);
    }

    private static void consultarHecho(Context ctx) {
        String coleccionId = ctx.pathParam("idHecho");
        // TODO: Lógica para obtener un hecho específico
    }

    private static void consultarSolicitudesEliminacion(Context ctx) {
        String hechoId = ctx.pathParam("idHecho");
        // TODO: Lógica para obtener todas las solicitudes de eliminación de un hecho
        // Ejemplo de respuesta:
        // ctx.json(/* lista de solicitudes de eliminación de un hecho */);
    }

    private static void consultarSolicitudEliminacion(Context ctx) {
        String hechoId = ctx.pathParam("idHecho");
        String solicitudId = ctx.pathParam("idSolicitudEliminacion");
        // TODO: Lógica para obtener una solicitud de eliminación específica
    }

    private static void crearSolicitudEliminacion(Context ctx) {
        String hechoId = ctx.pathParam("idHecho");
        // TODO: Lógica para crear colección
        ctx.status(201).result("Solicitud de eliminación creada");
    }

    private static void modificarSolicitudEliminacion(Context ctx) {
        String hechoId = ctx.pathParam("idHecho");
        String solicitudId = ctx.pathParam("idSolicitudEliminacion");
        // TODO: Lógica para modificar solicitud de eliminación
    }

    private static void crearReporte(Context ctx) {
        String hechoId = ctx.pathParam("idHecho");
        // TODO: Lógica para reportar un hecho
    }

}