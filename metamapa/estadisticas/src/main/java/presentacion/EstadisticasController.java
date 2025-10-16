package presentacion;

import Modelo.*;
import io.javalin.Javalin;
import io.javalin.http.Context;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.util.*;

public class EstadisticasController {

    public static void addRoutes(Javalin app) {

        // Endpoints de Estadísticas
        app.get("/api/estadisticas/colecciones/{handle}/provincia-mas-reportada", EstadisticasController::provinciaMasReportadaPorColeccionHandler);
        app.get("/api/estadisticas/categorias/mas-reportada", EstadisticasController::categoriaMasReportadaHandler);
        app.get("/api/estadisticas/categorias/{nombre}/provincia-mas-reportada", EstadisticasController::provinciaMasReportadaPorCategoriaHandler);
        app.get("/api/estadisticas/categorias/{nombre}/hora-mas-frecuente", EstadisticasController::horaMasFrecuentePorCategoriaHandler);
        app.get("/api/estadisticas/spam", EstadisticasController::consultarTotalSpamHandler);
    }


    private static void provinciaMasReportadaPorColeccionHandler(Context ctx) {
        /*String handle = ctx.pathParam("handle");
        Optional<Coleccion> coleccionOpt = RepositorioColecciones.get().getColeccion(handle);

        if (coleccionOpt.isPresent()) {
            Coleccion coleccion = coleccionOpt.get();

            String provincia = coleccion.provinciaMasReportada();
            ctx.status(200).json(provincia);
        } else {
            ctx.status(404).json(Map.of("error", "Colección no encontrada"));
        }*/
    }

    private static void categoriaMasReportadaHandler(Context ctx) {
        /*
        Optional<Categoria> categoriaOpt = GeneradorEstadisticas.getCategorias().stream()
                .max(Comparator.comparingInt(Categoria::hechosTotales));

        if (categoriaOpt.isPresent()) {
            ctx.status(200).json(categoriaOpt.get());
        } else {
            ctx.status(404).json(Map.of("error", "No hay categorías para evaluar"));
        }*/
    }


    private static void provinciaMasReportadaPorCategoriaHandler(Context ctx) {
        /*String nombreCategoria = ctx.pathParam("nombre");


        Optional<Categoria> categoriaOpt = GeneradorEstadisticas.getCategorias().stream()
                .filter(c -> c.getNombre().equalsIgnoreCase(nombreCategoria))
                .findFirst();

        if (categoriaOpt.isPresent()) {

            Provincia provincia = categoriaOpt.get().provinciaMasReportada();

            if (provincia != null) {
                ctx.status(200).json(provincia);
            } else {
                ctx.status(404).json(Map.of("error", "No hay estadísticas de provincia para esta categoría"));
            }
        } else {
            ctx.status(404).json(Map.of("error", "Categoría no encontrada"));
        }*/
    }

    private static void horaMasFrecuentePorCategoriaHandler(Context ctx) {
        /*String nombreCategoria = ctx.pathParam("nombre");


        Optional<Categoria> categoriaOpt = GeneradorEstadisticas.getCategorias().stream()
                .filter(c -> c.getNombre().equalsIgnoreCase(nombreCategoria))
                .findFirst();

        if (categoriaOpt.isPresent()) {

            int hora = categoriaOpt.get().horaMasFrecuente();

            if (hora != -1) {
                ctx.status(200).json(Map.of("hora", hora));
            } else {
                ctx.status(404).json(Map.of("error", "No hay estadísticas por hora para esta categoría"));
            }
        } else {
            ctx.status(404).json(Map.of("error", "Categoría no encontrada"));
        }*/
    }

    private static void consultarTotalSpamHandler(Context ctx) {
        // Esta es una estadística global, por lo que la pedimos directamente al generador.
        /*int totalSpam = GeneradorEstadisticas.getCantidadSpam();
        ctx.status(200).json(Map.of("total_spam", totalSpam));*/
}
}