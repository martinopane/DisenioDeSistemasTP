package presentacion;

import Modelo.*;
import Persistencia.*; // Importar entidades
import Persistencia.Repositorios.*; // Importar repositorios
import io.javalin.Javalin;
import io.javalin.http.Context;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.nio.file.Files;
import java.nio.file.Path;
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


    private static void provinciaMasReportadaPorColeccionHandler(Context ctx) throws Exception {
        String handle = ctx.pathParam("handle");
        ColeccionEntidad coleccion = RepositorioColecciones.get().findByHandle(handle);

        if (coleccion == null) {
            ctx.status(404).result("Colección no encontrada");
            return;
        }
       
        ProvinciaEntidad provincia = coleccion.getProvincia();

        if (provincia == null) {
            ctx.status(404).result("No hay datos de provincia para esta colección");
            return;
        }

        responder(ctx, Map.of("nombre", provincia.getNombre()), formatoEsCSV(ctx), "provincia_mas_reportada_" + coleccion.getHandle() + ".csv");
    }

    private static void categoriaMasReportadaHandler(Context ctx) throws Exception {
        List<CategoriaEntidad> categorias = RepositorioCategorias.get().listAll();

        if (categorias == null || categorias.isEmpty()) {
            ctx.status(404).result("No se encontraron categorías");
            return;
        }

     
        Optional<CategoriaEntidad> masReportada = categorias.stream()
                .max(Comparator.comparingInt(c ->
                        c.getEstadisticaHoras().stream()
                                .mapToInt(EstadisticaHoraEntidad::getCantidad)
                                .sum()
                ));

        if (masReportada.isPresent()) {
            responder(ctx,Map.of("nombre", masReportada.get().getNombre()), formatoEsCSV(ctx),"categoria_mas_reportada.csv");
        } else {
            ctx.status(404).result("No hay datos de categorías");
        }
    }

    private static void provinciaMasReportadaPorCategoriaHandler(Context ctx) throws Exception {
        String nombreCategoria = ctx.pathParam("nombre");
        // Asumiendo que findByName busca por el nombre (String)
        CategoriaEntidad categoria = RepositorioCategorias.get().findByName(nombreCategoria);

        if (categoria == null) {
            ctx.status(404).result("Categoría no encontrada");
            return;
        }

        
        ProvinciaEntidad provincia = categoria.getProvinciaMasReportada();

        if (provincia == null) {
            ctx.status(404).result("No hay datos de provincia para esta categoría");
            return;
        }

        // Asumimos que ProvinciaEntidad tiene getNombre()
        responder(ctx, Map.of("nombre", provincia.getNombre()), formatoEsCSV(ctx), "provincia_mas_reportada_" + categoria.getNombre() + ".csv");
    }

    private static void horaMasFrecuentePorCategoriaHandler(Context ctx) throws Exception {
        String nombreCategoria = ctx.pathParam("nombre");
        CategoriaEntidad categoria = RepositorioCategorias.get().findByName(nombreCategoria);

        if (categoria == null) {
            ctx.status(404).result("Categoría no encontrada");
            return;
        }

        // CategoriaEntidad ya tiene este dato precalculado
        int hora = categoria.getHoraMasReportada();

        // El modelo Categoria.java devuelve -1 si no hay datos
        if (hora == -1) {
             ctx.status(404).result("No hay datos de hora para esta categoría");
             return;
        }

        responder(ctx, Map.of("hora", hora), formatoEsCSV(ctx), "hora_mas_frecuente_" + categoria.getNombre() + ".csv");
    }

    private static void consultarTotalSpamHandler(Context ctx) throws Exception {
        EstadisticasGeneralesEntidad estadisticas = RepositorioEstadisticasGenerales.get().getReciente();

        if (estadisticas == null) {
            ctx.status(404).result("Estadísticas generales no encontradas");
            return;
        }

        // Asumimos que EstadisticasGeneralesEntidad tiene un getter getTotalSpam()
        int totalSpam = estadisticas.getCantidadSpam();

        responder(ctx, Map.of("totalSpam", totalSpam), formatoEsCSV(ctx), "cantidad_de_spam.csv");
    }

    /** Determina si el usuario pidió CSV (por query param o header) */
    private static boolean formatoEsCSV(Context ctx) {
        String formato = ctx.queryParam("formato");
        String accept = ctx.header("Accept");
        return "csv".equalsIgnoreCase(formato)
                || (accept != null && accept.contains("text/csv"));
    }

    private static void responder(Context ctx, Map<String, Object> dato, boolean csv, String nombreArchivo) throws Exception {
        responder(ctx, List.of(dato), csv, nombreArchivo);
    }

    private static void responder(Context ctx, List<Map<String, Object>> datos, boolean csv, String nombreArchivo) throws Exception {
        if (csv) {
            Path tempFile = Files.createTempFile(nombreArchivo, ".csv");
            GeneradorCSV.generarCSV(datos, tempFile.toString());
            ctx.contentType("text/csv");
            ctx.header("Content-Disposition", "attachment; filename=" + nombreArchivo + ".csv");
            ctx.result(Files.newInputStream(tempFile));
        } else {
            ctx.json(datos);
        }
    }

}