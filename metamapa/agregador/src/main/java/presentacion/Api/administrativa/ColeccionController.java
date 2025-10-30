package presentacion.Api.administrativa;

import java.time.LocalDate;
import java.util.*;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import modelo.Colecciones.Coleccion;
import modelo.Colecciones.Cuenta;
import modelo.Consenso.Consenso;
import modelo.Consenso.ConsensoFactory;
import modelo.Criterios.*;
import persistencia.RepositorioColecciones;

public class ColeccionController {

    public static void addRoutes(Javalin app) {

        app.post("/admin/colecciones", ColeccionController::crearColeccionHandler);
        app.put("/admin/colecciones/{handle}", ColeccionController::reemplazarColeccionHandler);
        app.patch("/admin/colecciones/{handle}", ColeccionController::modificarColeccionHandler);
        app.delete("/admin/colecciones/{handle}", ColeccionController::eliminarColeccionHandler);


        // Ejemplo de uso: Navegación filtrada sobre una colección
        //app.get("/colecciones/{idColeccion}/hechos&filtroUbicacion=Argentina", ColeccionController::consultarHechoHandler);

        // Ejemplo de uso: Navegación curada o irrestricta sobre una colección.
        //app.get("/colecciones/{idColeccion}/hechos&navegacion=irrestricta", ColeccionController::consultarHechoHandler);


        /*
        // Operaciones CRUD sobre las colecciones
        app.get("/colecciones", ColeccionController::consultarColeccionesHandler);
        app.get("/colecciones/{idColeccion}", ColeccionController::consultarColeccionHandler);
        app.post("/admin/colecciones", ColeccionController::crearColeccionHandler);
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

*/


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

        Map<String, Object> body = ctx.bodyAsClass(Map.class);
        RepositorioColecciones repo = RepositorioColecciones.get();

        try {
            String handle = (String) body.get("handle");

            // Verificación: No crear si el handle ya existe
            if (repo.getColeccion(handle).isPresent()) {
                ctx.status(HttpStatus.CONFLICT).json("Error: Ya existe una colección con el handle '" + handle + "'"); // Usar 409 Conflict
                return;
            }

            // --- 1. Preparar los objetos ---
            Consenso consenso = ConsensoFactory.crear((String) body.get("consenso"));
            List<CriterioDePertenencia> criterios = parsearCriterios((List<Map<String, Object>>) body.get("criterios"));
            Cuenta creador = null; // TODO: Implementar autenticación para obtener la cuenta admin

            // --- 2. Crear y guardar ---
            Coleccion nuevaColeccion = new Coleccion(); //
            nuevaColeccion.setTitulo((String) body.get("titulo"));
            nuevaColeccion.setDescripcion((String) body.get("descripcion"));
            nuevaColeccion.setHandler(handle);
            nuevaColeccion.setConsenso(consenso);
            nuevaColeccion.setCriteriosDePertenencia(criterios);
            nuevaColeccion.setCreador(creador); // Asignar la Cuenta

            repo.salvarColeccion(nuevaColeccion);
            ctx.status(HttpStatus.CREATED).json(nuevaColeccion.toMap());

        } catch (Exception e) {
            ctx.status(HttpStatus.BAD_REQUEST).json("Error en el formato del JSON o al guardar: " + e.getMessage()); // Usar 400 Bad Request
            e.printStackTrace(); // Loguear el error para debug
        }
    }


    private static void reemplazarColeccionHandler(Context ctx) {
        String handle = ctx.pathParam("handle");
        RepositorioColecciones repo = RepositorioColecciones.get();
        Optional<Coleccion> coleccionOpt = repo.getColeccion(handle); // Buscar por handle

        if (coleccionOpt.isEmpty()) {
            ctx.status(HttpStatus.NOT_FOUND).json("Colección no encontrada con handle: " + handle); // Usar 404 Not Found
            return;
        }

        Map<String, Object> body = ctx.bodyAsClass(Map.class);
        Coleccion coleccion = coleccionOpt.get();

        try {
            // Actualizamos TODOS los campos relevantes (PUT reemplaza)
            // No permitimos cambiar el creador original
            coleccion.setTitulo((String) body.get("titulo"));
            coleccion.setDescripcion((String) body.get("descripcion"));
            coleccion.setHandler((String) body.get("handle")); // Ppodría necesitar validación extra
            coleccion.setConsenso(ConsensoFactory.crear((String) body.get("consenso")));
            coleccion.setCriteriosDePertenencia(parsearCriterios((List<Map<String, Object>>) body.get("criterios")));

            repo.actualizarColeccion(coleccion);
            ctx.status(HttpStatus.OK).json(coleccion.toMap());

        } catch (Exception e) {
            ctx.status(HttpStatus.BAD_REQUEST).json("Error en el formato del JSON o al actualizar: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void modificarColeccionHandler(Context ctx) {
        String handle = ctx.pathParam("handle");
        RepositorioColecciones repo = RepositorioColecciones.get();
        Optional<Coleccion> coleccionOpt = repo.getColeccion(handle);

        if (coleccionOpt.isEmpty()) {
            ctx.status(HttpStatus.NOT_FOUND).json("Colección no encontrada con handle: " + handle);
            return;
        }

        Map<String, Object> body = ctx.bodyAsClass(Map.class);
        Coleccion coleccion = coleccionOpt.get();

        try {
            boolean modificado = false; // Flag para saber si hubo cambios

            // Actualización parcial (PATCH modifica solo lo que viene)
            if (body.containsKey("titulo")) {
                coleccion.setTitulo((String) body.get("titulo"));
                modificado = true;
            }
            if (body.containsKey("descripcion")) {
                coleccion.setDescripcion((String) body.get("descripcion"));
                modificado = true;
            }
            if (body.containsKey("handle")) {
                coleccion.setHandler((String) body.get("handle"));
                modificado = true;
            }
            if (body.containsKey("consenso")) {
                coleccion.setConsenso(ConsensoFactory.crear((String) body.get("consenso")));
                modificado = true;
            }
            // "Agregar o quitar fuentes" se implementa cambiando los criterios
            if (body.containsKey("criterios") /* || body.containsKey("otros_criterios") */) {
                List<Map<String, Object>> criterios = (List<Map<String, Object>>) body.get("criterios");
                coleccion.setCriteriosDePertenencia(parsearCriterios(criterios));
                modificado = true;
            }

            // Solo actualizamos si hubo cambios
            if (modificado) {
                repo.actualizarColeccion(coleccion);
            }

            ctx.status(HttpStatus.OK).json(coleccion.toMap());

        } catch (Exception e) {
            ctx.status(HttpStatus.BAD_REQUEST).json("Error en el formato del JSON o al modificar: " + e.getMessage());
            e.printStackTrace();
        }
    }
    private static void eliminarColeccionHandler(Context ctx) {
        String handle = ctx.pathParam("handle");
        RepositorioColecciones repo = RepositorioColecciones.get();
        Optional<Coleccion> coleccionOpt = repo.getColeccion(handle);

        if (coleccionOpt.isEmpty()) {
            ctx.status(404).json("Colección no encontrada con handle: " + handle);
            return;
        }

        try {
            repo.delete(coleccionOpt.get());
            ctx.status(204); // "No Content" - Éxito, sin nada que devolver
        } catch (Exception e) {
            ctx.status(500).json("Error al eliminar la colección: " + e.getMessage());
            e.printStackTrace();
        }
    }



    private static List<CriterioDePertenencia> parsearCriterios(List<Map<String, Object>> criteriosRaw) {
        List<CriterioDePertenencia> criterios = new ArrayList<>();

        for (Map<String, Object> c : criteriosRaw) {
            String tipo = (String) c.get("tipo");

            switch (tipo.toLowerCase()) {
                case "categoria":
                    String nombreCat = (String) c.get("categoria");
                    if (nombreCat != null) {
                        criterios.add(new CriterioCategoria(nombreCat));
                    }
                    break;
                case "fechahecho":
                    LocalDate desde = (LocalDate) c.get("fechaDesde");
                    LocalDate hasta = (LocalDate) c.get("fechaHasta");
                    criterios.add(new CriterioFechaHecho(desde, hasta));
                    break;
                case "fechaCarga":
                    desde = (LocalDate) c.get("fechaDesde");
                    hasta = (LocalDate) c.get("fechaHasta");
                    criterios.add(new CriterioFechaCarga(desde, hasta));
                    break;
                case "Origen":
                    String origen = (String) c.get("origen");
                    criterios.add(new CriterioOrigen(origen));
                    break;
                default:
                    System.out.println("Criterio no reconocido: " + tipo);
            }
        }


        // TODO: Añadir más criterios si se necesitan (fecha, ubicación, etc.)
        // if (body.containsKey("criterio_fecha_desde")) { ... }

        return criterios;
    }

    /*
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
        // TODO: Lógica para obtener hechos de la colección
    }

    private static void consultarHechoHandler(Context ctx) {
        String coleccionId = ctx.pathParam("idColeccion");
        String hechoId = ctx.pathParam("idHecho");
        // TODO: Lógica para obtener un hecho específico de la colección
    }


     */

}