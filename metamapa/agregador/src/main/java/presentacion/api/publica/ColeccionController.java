package presentacion.api.publica;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import modelo.Colecciones.Coleccion;
import modelo.Colecciones.Hecho;
import modelo.Consenso.Consenso;
import modelo.Consenso.ConsensoFactory;
import modelo.Consenso.ConsensoTrue;
import modelo.Criterios.CriterioCategoria;
import modelo.Criterios.CriterioDePertenencia;
import modelo.Criterios.CriterioFechaHecho;
import modelo.Criterios.Filtrador;
import persistencia.RepositorioColecciones;
import persistencia.RepositorioHechos;

public class   ColeccionController {

    public static void addRoutes(Javalin app) {

        // Operaciones CRUD sobre las colecciones
        app.get("/colecciones", ColeccionController::consultarColeccionesHandler);
        app.get("/colecciones/{handle}", ColeccionController::consultarColeccionHandler);

        // Consulta de hechos dentro de una colección.
        app.get("/colecciones/{handle}/hechos", ColeccionController::consultarHechosHandler);
        app.get("/colecciones/{handle}/hechos/{idHecho}", ColeccionController::consultarHechoHandler);

        // Ejemplo de uso: Navegación filtrada sobre una colección
        //app.get("/colecciones/{idColeccion}/hechos&filtroUbicacion=Argentina", ColeccionController::consultarHechoHandler);

        // Ejemplo de uso: Navegación curada o irrestricta sobre una colección.
        //app.get("/colecciones/{idColeccion}/hechos&navegacion=irrestricta", ColeccionController::consultarHechoHandler);

    }


    private static void consultarColeccionesHandler(Context ctx) {
        List<Coleccion> colecciones = RepositorioColecciones.get().getColecciones();

        List<Object> coleccionesDTO = colecciones.stream()
                .map(Coleccion::toMap) // Usa el toMap() que creamos
                .collect(Collectors.toList());

        ctx.status(200).json(coleccionesDTO);
    }
    private static void consultarColeccionHandler(Context ctx) {
        String handle = ctx.pathParam("handle");
        final Optional<Coleccion> resultadoBusqueda = RepositorioColecciones.get().getColeccion(handle);

        if (resultadoBusqueda.isPresent()) {
            ctx.status(200).json(resultadoBusqueda.get().toMap()); // Usa el toMap()
        } else {
            ctx.status(404).json("Colección no encontrada con handle: " + handle);
        }
    }

    private static void consultarHechosHandler(Context ctx) {
        String handle = ctx.pathParam("handle");
        final Optional<Coleccion> coleccionOpt = RepositorioColecciones.get().getColeccion(handle);

        if (coleccionOpt.isEmpty()) {
            ctx.status(HttpStatus.NOT_FOUND).json("Colección no encontrada con handle: " + handle);
            return;
        }

        Coleccion coleccion = coleccionOpt.get();
        List<Hecho> hechos = RepositorioHechos.getInstancia().findAll(); // Trae TODOS los hechos
        // Obtenemos la instancia del Singleton
        Filtrador filtrador = Filtrador.getInstancia();

        // IMPORTANTE: Esta es la lógica central que falta
        // coleccion.getHechos() debería aplicar los criterios DE LA COLECCIÓN
        // y traer los hechos de la BBDD.
        // Por ahora, asumimos que trae TODOS los hechos y filtramos después.

        // 1. Filtrar por criterios de la COLECCIÓN (con chequeo null)
        List<CriterioDePertenencia> criteriosColeccion = coleccion.getCriteriosDePertenencia();
        if (criteriosColeccion == null) {
            criteriosColeccion = new ArrayList<>(); // Asegurar lista vacía si es null
        }
        List<Hecho> hechosDeLaColeccion = filtrador.filtrarHechos(hechos, criteriosColeccion);


        // 2. Filtrar por criterios de la QUERY
        List<CriterioDePertenencia> criteriosQuery = new ArrayList<>();
        String categoria = ctx.queryParam("categoria");
        if (categoria != null && !categoria.isEmpty()) {
            criteriosQuery.add(new CriterioCategoria(categoria));
        }
        LocalDate fechaDesde = ctx.queryParamAsClass("fecha_desde", LocalDate.class).getOrDefault(null);
        LocalDate fechaHasta = ctx.queryParamAsClass("fecha_hasta", LocalDate.class).getOrDefault(null);
        if (fechaDesde != null || fechaHasta != null) {
            criteriosQuery.add(new CriterioFechaHecho(fechaDesde, fechaHasta));
        }
        // TODO: Añadir CriterioUbicacion

        List<Hecho> hechosFiltrados;
        if (hechosDeLaColeccion == null) {
            System.err.println("WARN: filtrador.filtrarHechos devolvió null para criterios de colección.");
            hechosFiltrados = new ArrayList<>(); // Usar lista vacía
        } else {
            hechosFiltrados = filtrador.filtrarHechos(hechosDeLaColeccion, criteriosQuery);
            if (hechosFiltrados == null) {
                System.err.println("WARN: filtrador.filtrarHechos devolvió null para criterios de query.");
                hechosFiltrados = new ArrayList<>();
            }
        }
        // TODO: Añadir CriterioUbicacion si vienen los params de lat/lng
        // if (latitud != null && longitud != null) {
        //    Ubicacion u = new Ubicacion(latitud, longitud); // Asumo un constructor
        //    criterios.add(new CriterioUbicacion(u));
        // }


        ModoNavegacion modo = ctx.queryParamAsClass("modo", ModoNavegacion.class)
                .getOrDefault(ModoNavegacion.IRRESTRICTA);

        List<Hecho> hechosFinales;
        if (modo == ModoNavegacion.CURADA) {
            // TODO: Asegurarse que cumpleConsenso maneje bien la lista hechosFiltrados
            hechosFinales = hechosFiltrados.stream()
                    .filter(coleccion::cumpleConsenso)
                    .collect(Collectors.toList());
        } else {
            hechosFinales = hechosFiltrados;
        }

        // 5. Responder con DTOs

        if (hechosFinales == null) {
            hechosFinales = new ArrayList<>();
        }
        List<Object> hechosDTO = hechosFinales.stream()
                .map(Hecho::toMap)
                .collect(Collectors.toList());

        ctx.status(HttpStatus.OK).json(hechosDTO);
    }

    private static void consultarHechoHandler(Context ctx) {
        String handle = ctx.pathParam("handle");
        Long idHecho = ctx.pathParamAsClass("idHecho", Long.class).get(); // Javalin valida que sea Long

        RepositorioColecciones repoCol = RepositorioColecciones.get();
        RepositorioHechos repoHechos = RepositorioHechos.getInstancia(); // Usar tu repo
        Filtrador filtrador = Filtrador.getInstancia(); // Usar tu filtrador

        // 1. Buscar colección por handle
        Optional<Coleccion> coleccionOpt = repoCol.getColeccion(handle);
        if (coleccionOpt.isEmpty()) {
            ctx.status(HttpStatus.NOT_FOUND).json("Colección no encontrada con handle: " + handle);
            return;
        }
        Coleccion coleccion = coleccionOpt.get();

        // 2. Buscar el hecho por ID

        Hecho hecho = repoHechos.obtenerPorId(idHecho);
        if (hecho == null) {
            ctx.status(HttpStatus.NOT_FOUND).json("Hecho no encontrado con ID: " + idHecho);
            return;
        }

        // 3. Validar que el hecho pertenezca a la colección

        List<CriterioDePertenencia> criteriosColeccion = coleccion.getCriteriosDePertenencia();
        boolean pertenece = filtrador.cumpleTodosLosCriterios(hecho, criteriosColeccion);

        if (pertenece) {

            ctx.status(HttpStatus.OK).json(hecho.toMap()); // Usa el toMap() de Hecho
        } else {

            ctx.status(HttpStatus.NOT_FOUND).json("Hecho ID " + idHecho + " no encontrado en la colección " + handle);
        }
    }
}

