package presentacion.api;

import io.javalin.Javalin;
import io.javalin.http.Context;

import modelo.Colecciones.Coleccion;
import persistencia.RepositorioColecciones;

public class ColeccionController {

    public static void addRoutes(Javalin app) {

        // Operaciones CRUD sobre las colecciones
        app.get("/colecciones", ColeccionController::consultarColecciones);
        app.get("/colecciones/{idColeccion}", ColeccionController::consultarColeccion);
        app.post("/colecciones", ColeccionController::crearColeccion);
        app.put("/colecciones/{idColeccion}", ColeccionController::reemplazarColeccion);
        app.patch("/colecciones/{idColeccion}", ColeccionController::modificarColeccion);
        app.delete("/colecciones/{idColeccion}", ColeccionController::eliminarColeccion);

        // Ejemplo de uso: Modificación del algoritmo de consenso.
        //app.patch("/colecciones/{idColeccion}", ColeccionController::modificarColeccion); BODY: { "algoritmoConsenso": "algoritmo_de_consenso" }

        // Agregar o quitar fuentes de hechos de una colección.
        app.get("/colecciones/{idColeccion}/fuentes", ColeccionController::consultarFuentes);
        app.get("/colecciones/{idColeccion}/fuentes/{idFuente}", ColeccionController::consultarFuente);
        app.post("/colecciones/{idColeccion}/fuentes", ColeccionController::crearFuente);
        app.delete("/colecciones/{idColeccion}/fuentes/{idFuente}", ColeccionController::eliminarFuente);

        // Consulta de hechos dentro de una colección.
        app.get("/colecciones/{idColeccion}/hechos", ColeccionController::consultarHechos);
        app.get("/colecciones/{idColeccion}/hechos/{idHecho}", ColeccionController::consultarHecho);

        // Ejemplo de uso: Navegación filtrada sobre una colección
        //app.get("/colecciones/{idColeccion}/hechos&filtroUbicacion=Argentina", ColeccionController::consultarHecho);

        // Ejemplo de uso: Navegación curada o irrestricta sobre una colección.
        //app.get("/colecciones/{idColeccion}/hechos&navegacion=irrestricta", ColeccionController::consultarHecho);

    }

    private static void consultarColecciones(Context ctx) {
        ctx.json(RepositorioColecciones.get().getColecciones());
    }

    private static void consultarColeccion(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        ctx.json(RepositorioColecciones.get().getColeccion(coleccionId));
        // TODO: Lógica para obtener una colección específica
    }

    private static void crearColeccion(Context ctx) {
        // TODO: Lógica para crear colección
        Coleccion nuevaColeccion = ctx.bodyAsClass(Coleccion.class);
        RepositorioColecciones.get().postColeccion(nuevaColeccion);
        ctx.status(201).result("Colección creada");
    }

    private static void reemplazarColeccion(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        // TODO: Lógica para reemplazar colección
    }

    private static void modificarColeccion(Context ctx) {
        String hechoId = ctx.pathParam("idColeccion");
        // TODO: Lógica para modificar colección
    }

    private static void eliminarColeccion(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        // TODO: Lógica para eliminar colección
    }

    private static void consultarFuentes(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        // TODO: Lógica para obtener fuentes de hechos de la colección
    }

    private static void consultarFuente(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        String fuenteId = ctx.pathParam("idFuente");
        // TODO: Lógica para obtener una fuente de hechos de la colección
    }

    private static void crearFuente(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        // TODO: Lógica para crear una fuente de hechos en la colección
    }

    private static void eliminarFuente(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        String fuenteId = ctx.pathParam("idFuente");
        // TODO: Lógica para eliminar una fuente de hechos de la colección
    }

    private static void consultarHechos(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        ctx.json(RepositorioColecciones.get().getHechosColeccion(coleccionId));
        // TODO: Lógica para obtener hechos de la colección
    }

    private static void consultarHecho(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        String hechoId = ctx.pathParam("idHecho");
        // TODO: Lógica para obtener un hecho específico de la colección
    }

}