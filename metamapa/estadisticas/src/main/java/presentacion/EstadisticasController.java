package presentacion;

import Modelo.*;
import Persistencia.BDUtils;
import Persistencia.Repositorios.*; // Importar repositorios
import io.javalin.Javalin;
import io.javalin.http.Context;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import presentacion.dtos.*;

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

    private static void getEstadisticasCategoria(Context ctx) throws Exception {
        EntityManager em = BDUtils.getEntityManager();
        CategoriaDTO dto;

        try {
            Long id = Long.valueOf(ctx.pathParam("id"));

            Categoria categoria = RepositorioCategorias.get().findById(em, id);

            if (categoria == null) {
                ctx.status(404).result("No existe categoria con la id " + id);
                return;
            }

            Long g = RepositorioGeneracion.get().getLastGeneracionEstadistica(em);

            List<EstadisticaProvinciaCategoria> estProvCat =
                    RepositorioEstadisticaProvinciaCategoria.get().findByCategoria(em, id, g);

            List<EstadisticaHoraCategoria> estHoraCat =
                    RepositorioEstadisticaHora.get().findByCategoria(em, id, g);

            /*List<EstadisticaProvinciaCategoria> estProvCat =
                    categoria.getEstadisticasProvincias().stream().filter(e -> e.getReporte().getId() == g).toList();

            List<EstadisticaHoraCategoria> estHoraCat =
                    categoria.getEstadisticaHoras().stream().filter(e -> e.getReporte().getId() == g).toList();
*/
            List<EstadisticaProvinciaDTO> provDTOs = estProvCat.stream()
                    .map(EstadisticaProvinciaDTO::from)
                    .toList();

            List<EstadisticaHoraDTO> horaDTOs = estHoraCat.stream()
                    .map(EstadisticaHoraDTO::from)
                    .toList();

            dto = new CategoriaDTO(
                    categoria.getNombre(),
                    (int) categoria.getId(),
                    categoria.getHechosTotales(),
                    provDTOs,
                    horaDTOs
            );

        } finally {
            em.close();
        }

        responder(ctx, dto.toMap(), formatoEsCSV(ctx), "categoria_" + LocalDate.now());
    }


    private static void getEstadisticasColeccion(Context ctx) throws Exception {
        EntityManager em = BDUtils.getEntityManager();

        try {
            Long id = Long.valueOf(ctx.pathParam("id"));

            Coleccion coleccion = RepositorioColecciones.get().findById(em, id);

            if (coleccion == null) {
                ctx.status(404).result("No existe coleccion con la id " + id);
                return;
            }

            Long g = RepositorioGeneracion.get().getLastGeneracionEstadistica(em);

            List<EstadisticaProvinciaColeccion> estProvCol =
                    RepositorioEstadisticaProvinciaColeccion.get().findByColeccion(em, id, g);

            List<EstadisticaProvinciaDTO> provDTOs = estProvCol.stream()
                    .map(EstadisticaProvinciaDTO::from)
                    .toList();

            ColeccionDTO dto = new ColeccionDTO(
                    (int) coleccion.getId(),
                    coleccion.getNombre(),
                    coleccion.getHandle(),
                    provDTOs
            );

            responder(ctx, dto.toMap(), formatoEsCSV(ctx), "coleccion_" + LocalDate.now());

        } finally {
            em.close();
        }
    }


    private static void getCategorias(Context ctx) throws Exception {
        EntityManager em = BDUtils.getEntityManager();

        try {
            List<Categoria> categorias = RepositorioCategorias.get().listAll(em);

            List<Map<String, Object>> mapeadas = categorias.stream()
                    .map(c -> new CategoriasDTO(
                            c.getNombre(),
                            (int) c.getId(),
                            c.getHechosTotales()
                    ).toMap())
                    .toList();

            responder(ctx, mapeadas, formatoEsCSV(ctx), "categorias_" + LocalDate.now());

        } finally {
            em.close();
        }
    }


    public static void getColecciones(Context ctx) throws Exception {
        EntityManager em = BDUtils.getEntityManager();

        try {
            List<Coleccion> colecciones = RepositorioColecciones.get().listAll(em);

            List<Map<String, Object>> mapeadas = colecciones.stream()
                    .map(c -> new ColeccionesDTO(
                            (int) c.getId(),
                            c.getNombre(),
                            c.getHandle()
                    ).toMap())
                    .toList();

            responder(ctx, mapeadas, formatoEsCSV(ctx), "colecciones_" + LocalDate.now());

        } finally {
            em.close();
        }
    }


    private static void getEstadisticasSpam(Context ctx) throws Exception {
        EntityManager em = BDUtils.getEntityManager();

        try {
            Long g = RepositorioGeneracion.get().getLastGeneracionEstadistica(em);
            EstadisticaSolicitudes estadistica =
                    RepositorioEstadisticasSolicitudes.get().getLastEstadistica(em, g);

            if (estadistica == null) {
                ctx.status(404).result("No hay estadisticas de solicitudes generadas.");
                return;
            }

            responder(ctx, estadistica.toMap(), formatoEsCSV(ctx),
                    "estadistica_solicitudes_" + LocalDate.now());

        } finally {
            em.close();
        }
    }


    private static boolean formatoEsCSV(Context ctx) {
        String formato = ctx.queryParam("formato");
        String accept = ctx.header("Accept");
        return "csv".equalsIgnoreCase(formato)
                || (accept != null && accept.contains("text/csv"));
    }

    private static void responder(Context ctx, Map<String, Object> dato, boolean csv, String nombreArchivo) throws Exception {
        if(!csv){
            ctx.json(dato);
        }
        else{
            responder(ctx, List.of(dato), true, nombreArchivo);
        }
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