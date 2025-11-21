package presentacion;

import Modelo.*;
import Persistencia.Repositorios.*; // Importar repositorios
import io.javalin.Javalin;
import io.javalin.http.Context;
import jakarta.transaction.Transactional;
import presentacion.dtos.CategoriaDTO;
import presentacion.dtos.CategoriasDTO;
import presentacion.dtos.ColeccionDTO;
import presentacion.dtos.ColeccionesDTO;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.*;

public class EstadisticasController {

    public static void addRoutes(Javalin app) {

        // Endpoints de Estadísticas
        app.get("/categorias", EstadisticasController::getCategorias); //devuelve todas las categorias
        app.get("/categorias/{id}", EstadisticasController::getEstadisticasCategoria); // devuelve la categoria y sus estadisticas
        app.get("/colecciones", EstadisticasController::getColecciones); //devuelve todas las colecciones
        app.get("/colecciones/{id}", EstadisticasController::getEstadisticasColeccion); // devuelve la coleccion y sus estadisticas
        app.get("/spam", EstadisticasController::getEstadisticasSpam); //devuelve las estadisticasDeSpam
    }

    @Transactional
    private static void getEstadisticasCategoria(Context ctx) throws Exception {
        String id = ctx.pathParam("id");
        Categoria categoria = RepositorioCategorias.get().findById(Integer.valueOf(id));

        if(categoria == null) {
            ctx.status(404).result("No existe categoria con la id " + id);
            return;
        }

        List<EstadisticaProvinciaCategoria> estadisticaProvinciaCategoria = RepositorioEstadisticaProvinciaCategoria.get().findByCategoria(categoria.getId());
        List<EstadisticaHoraCategoria> estadisticaHoraCategoria = RepositorioEstadisticaHora.get().findByCategoria(categoria.getId());
        CategoriaDTO categoriaDTO = new CategoriaDTO(categoria.getNombre(), (int) categoria.getId(), categoria.getHechosTotales(), estadisticaProvinciaCategoria, estadisticaHoraCategoria);

        Map<String, Object> categoriaMapeada = categoriaDTO.toMap();

        responder(ctx, categoriaMapeada, formatoEsCSV(ctx), "categoria_" + LocalDate.now());
    }

    @Transactional
    private static void getEstadisticasColeccion(Context ctx) throws Exception {
        String id = ctx.pathParam("id");
        Coleccion coleccion = RepositorioColecciones.get().findById(Integer.valueOf(id));

        if (coleccion == null) {
            ctx.status(404).result("No existe coleccion con la id " + id);
            return;
        }

        List<EstadisticaProvinciaColeccion> estadisticaProvinciaColeccion = RepositorioEstadisticaProvinciaColeccion.get().findByColeccion(coleccion.getId());

        ColeccionDTO coleccionDTO = new ColeccionDTO((int) coleccion.getId(), coleccion.getNombre(), coleccion.getHandle(), estadisticaProvinciaColeccion);

        Map<String, Object> coleccionMapeada = coleccionDTO.toMap();

        responder(ctx, coleccionMapeada, formatoEsCSV(ctx), "coleccion_" + LocalDate.now());
    }

    @Transactional
    private static void getCategorias(Context ctx) throws Exception {
        List<Categoria> categorias = RepositorioCategorias.get().listAll();

        if(categorias == null) {
            ctx.status(404).result("Algo fallo...");
            return;
        }

        List<Map<String, Object>> categoriasMapeadas = new ArrayList<>();

        for(Categoria c : categorias) {
            CategoriasDTO categoria = new CategoriasDTO(c.getNombre(), (int) c.getId(), c.getHechosTotales());
            categoriasMapeadas.add(categoria.toMap());
        }

        responder(ctx, categoriasMapeadas, formatoEsCSV(ctx), "categorias_" + LocalDate.now());
    }

    @Transactional
    public static void getColecciones(Context ctx) throws Exception {
        List<Coleccion> colecciones = RepositorioColecciones.get().listAll();

        if(colecciones == null) {
            ctx.status(404).result("Algo fallo...");
            return;
        }

        List<Map<String, Object>> coleccionesMapeadas = new ArrayList<>();

        for(Coleccion c : colecciones) {
            ColeccionesDTO coleccion = new ColeccionesDTO((int) c.getId(), c.getNombre(), c.getHandle());
            coleccionesMapeadas.add(coleccion.toMap());
        }

        responder(ctx, coleccionesMapeadas, formatoEsCSV(ctx), "colecciones_" + LocalDate.now());
    }

    @Transactional
    private static void getEstadisticasSpam(Context ctx) throws Exception {
        EstadisticaSolicitudes estadistica = RepositorioEstadisticasSolicitudes.get().getLastEstadistica();

        if(estadistica == null) {
            ctx.status(404).result("No hay estadisticas de solicitudes generadas.");
            return;
        }

        Map<String, Object> estadisticaMapeada = estadistica.toMap();

        responder(ctx, estadisticaMapeada, formatoEsCSV(ctx), "estadistica_solicitudes_" + LocalDate.now());
    }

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