package presentacion.api;

import io.javalin.Javalin;
import io.javalin.http.Context;

import java.util.Optional;

import modelo.Colecciones.Coleccion;
import java.util.ArrayList;
import java.util.Optional;
import modelo.Colecciones.Coleccion;
import modelo.Colecciones.Hecho;
import modelo.Criterios.CriterioDePertenencia;


import persistencia.RepositorioColecciones;

public class ColeccionController {

    public static void addRoutes(Javalin app) {

        // Operaciones CRUD sobre las colecciones
        app.get("/colecciones", ColeccionController::consultarColeccionesHandler);
        app.get("/colecciones/{idColeccion}", ColeccionController::consultarColeccionHandler);
        app.post("/colecciones", ColeccionController::crearColeccionHandler);
        app.put("/colecciones/{idColeccion}", ColeccionController::reemplazarColeccionHandler);
        app.patch("/colecciones/{idColeccion}", ColeccionController::modificarColeccionHandler);
        app.delete("/colecciones/{idColeccion}", ColeccionController::eliminarColeccionHandler);

        // Ejemplo de uso: Modificación del algoritmo de consenso.
        //app.patch("/colecciones/{idColeccion}", ColeccionController::modificarColeccionHandler); BODY: { "algoritmoConsenso": "algoritmo_de_consenso" }

        // Agregar o quitar fuentes de hechos de una colección.
        app.get("/colecciones/{idColeccion}/fuentes", ColeccionController::consultarFuentesHandler);
        app.get("/colecciones/{idColeccion}/fuentes/{idFuente}", ColeccionController::consultarFuenteHandler);
        app.post("/colecciones/{idColeccion}/fuentes", ColeccionController::crearFuenteHandler);
        app.delete("/colecciones/{idColeccion}/fuentes/{idFuente}", ColeccionController::eliminarFuenteHandler);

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

    private static void crearColeccion(Coleccion coleccion, Context ctx) {
        String bodyString = ctx.body();
        System.out.println("Creando coleccion: " + bodyString);
        System.out.println(coleccion);

        Coleccion coleccionCreada = RepositorioColecciones.get().agregarColeccion(coleccion);
        // Javalin captura automáticamente las excepciones
        ctx.status(201).json(coleccionCreada);
    }

    private static void crearColeccionHandler(Context ctx) {
        Coleccion argumentoColeccion = ctx.bodyAsClass(Coleccion.class);
        ColeccionController.crearColeccion(argumentoColeccion, ctx);
    }

    private static void reemplazarColeccionHandler(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        Coleccion argumentoColeccion = ctx.bodyAsClass(Coleccion.class);
        final Optional<Coleccion> resultadoColeccion = RepositorioColecciones.get().getColeccion(coleccionId);

        if (resultadoColeccion.isPresent()) {

            Coleccion coleccionExistente = resultadoColeccion.get();

            /* TODO
            argumentoColeccion.setIdentificador(coleccionId);

            // Validar la colección actualizada

            // Actualizar la colección
            argumentoColeccion.setHandler(resultadoColeccion.get().getHandler());
            RepositorioColecciones.get().agregarColeccion(argumentoColeccion);

            ctx.json(argumentoColeccion);
            */
        } else {
            crearColeccion(argumentoColeccion, ctx);
        }
    }

    private static void modificarColeccionHandler(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        Optional<Coleccion> coleccionOptional = RepositorioColecciones.get().getColeccion(coleccionId);

        if (!coleccionOptional.isPresent()) {
            ctx.status(404).result("Colección no encontrada");
            return;
        }

        Coleccion coleccionExistente = coleccionOptional.get();
        Coleccion cambios = ctx.bodyAsClass(Coleccion.class);

        // Aplicar solo los cambios no nulos
        if (cambios.getTitulo() != null) {
            coleccionExistente.setTitulo(cambios.getTitulo());
        }
        if (cambios.getDescripcion() != null) {
            coleccionExistente.setDescripcion(cambios.getDescripcion());
        }
        if (cambios.getHechos() != null) {
            coleccionExistente.setHechos(new ArrayList<>(cambios.getHechos()));
        }
        if (cambios.getCriteriosDePertenencia() != null) {
            coleccionExistente.setCriteriosDePertenencia(
                    new ArrayList<>(cambios.getCriteriosDePertenencia())
            );
        }

        // Validar la colección modificada
        ArrayList<String> errores = new ArrayList<>();
        if (!Coleccion.esValida(coleccionExistente, errores)) {
            ctx.status(400).result("Colección inválida: " + String.join(", ", errores));
            return;
        }

        // Actualizar la colección en el repositorio
        RepositorioColecciones.get().actualizarColeccion(coleccionId, coleccionExistente);

        // Devolver la colección actualizada
        ctx.json(coleccionExistente);
    }

    private static void eliminarColeccionHandler(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        // TODO: Lógica para eliminar colección
    }

    private static void consultarFuentesHandler(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        // TODO: Lógica para obtener fuentes de hechos de la colección
    }

    private static void consultarFuenteHandler(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        String fuenteId = ctx.pathParam("idFuente");
        // TODO: Lógica para obtener una fuente de hechos de la colección
    }

    private static void crearFuenteHandler(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        // TODO: Lógica para crear una fuente de hechos en la colección
    }

    private static void eliminarFuenteHandler(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        String fuenteId = ctx.pathParam("idFuente");
        // TODO: Lógica para eliminar una fuente de hechos de la colección
    }

    private static void consultarHechosHandler(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        ctx.json(RepositorioColecciones.get().getHechosColeccion(coleccionId));
        // TODO: Lógica para obtener hechos de la colección
    }

    private static void consultarHechoHandler(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        String hechoId = ctx.pathParam("idHecho");
        // TODO: Lógica para obtener un hecho específico de la colección
    }

}