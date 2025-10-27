package presentacion;

import Modelo.*;
import Persistencia.*; // Importar entidades
import Persistencia.Repositorios.*; // Importar repositorios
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

        
        ctx.json(Map.of("nombre", provincia.getNombre()));
    }
private static void categoriaMasReportadaHandler(Context ctx) {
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
            ctx.json(Map.of("nombre", masReportada.get().getNombre()));
        } else {
            ctx.status(404).result("No hay datos de categorías");
        }
    }

  private static void provinciaMasReportadaPorCategoriaHandler(Context ctx) {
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
        ctx.json(Map.of("nombre", provincia.getNombre()));
    }

   private static void horaMasFrecuentePorCategoriaHandler(Context ctx) {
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

        ctx.json(Map.of("hora", hora));
    }

    private static void consultarTotalSpamHandler(Context ctx) {
        EstadisticasGeneralesEntidad estadisticas = getEstadisticasGenerales();

        if (estadisticas == null) {
            ctx.status(404).result("Estadísticas generales no encontradas");
            return;
        }

        // Asumimos que EstadisticasGeneralesEntidad tiene un getter getTotalSpam()
        int totalSpam = estadisticas.getCantidadSpam();

        ctx.json(Map.of("totalSpam", totalSpam));
    }

}