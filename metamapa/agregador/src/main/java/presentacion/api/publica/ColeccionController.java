package presentacion.api.publica;

import java.util.ArrayList;
import java.util.Optional;

import io.javalin.Javalin;
import io.javalin.http.Context;
import modelo.Colecciones.Coleccion;
import persistencia.RepositorioColecciones;

public class   ColeccionController {

    public static void addRoutes(Javalin app) {

        // Operaciones CRUD sobre las colecciones
        app.get("/colecciones", ColeccionController::consultarColeccionesHandler);
        app.get("/colecciones/{idColeccion}", ColeccionController::consultarColeccionHandler);

        // Consulta de hechos dentro de una colección.
        app.get("/colecciones/{idColeccion}/hechos", ColeccionController::consultarHechosHandler);
        app.get("/colecciones/{idColeccion}/hechos/{idHecho}", ColeccionController::consultarHechoHandler);

        // Ejemplo de uso: Navegación filtrada sobre una colección
        //app.get("/colecciones/{idColeccion}/hechos&filtroUbicacion=Argentina", ColeccionController::consultarHechoHandler);

        // Ejemplo de uso: Navegación curada o irrestricta sobre una colección.
        //app.get("/colecciones/{idColeccion}/hechos&navegacion=irrestricta", ColeccionController::consultarHechoHandler);

    }

    private static void consultarColeccionesHandler(Context ctx) {
        ctx.status(200);
        ctx.json(RepositorioColecciones.get().getColecciones());
    }

    private static void consultarColeccionHandler(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        final Optional<Coleccion> resultadoBusqueda = RepositorioColecciones.get().getColeccion(coleccionId);
        if (resultadoBusqueda.isPresent()) {
            ctx.status(200).json(resultadoBusqueda.get());
        } else {
            ctx.status(404);
        }
    }

    private static void consultarHechosHandler(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        // TODO: Lógica para obtener hechos de la colección
    }

    private static void consultarHechoHandler(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        String hechoId = ctx.pathParam("idHecho");
        // TODO: Lógica para obtener un hecho específico de la colección
    }

}