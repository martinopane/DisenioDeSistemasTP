package presentacion.Api.publica;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.Handler;
import io.javalin.http.HttpStatus;

import jakarta.persistence.EntityManager;
import modelo.Colecciones.Cuenta;
import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Hecho;
import modelo.SolicitudEliminacion.SolicitudEliminacion;
import persistencia.RepositorioFuentes;
import persistencia.RepositorioHechos;
import modelo.Colecciones.Fuentes.TipoFuente;
import persistencia.RepositorioSolicitudes;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class HechoController {

    private static final RepositorioHechos repositorioHechos = RepositorioHechos.getInstancia();
    private static final RepositorioSolicitudes repositorioSolicitudes = RepositorioSolicitudes.getSolicitudInstancia();


    public static void addRoutes(Javalin app) {
        // Operaciones CRUD sobre los hechos
        app.get("/hechos", HechoController::consultarHechosHandler);
        app.get("/hechos/mapa", HechoController::consultarHechosParaMapaHandler);
        app.get("/hechos/{idHecho}", HechoController::consultarHechoHandler);
        app.get("/api/hechos/buscar", HechoController::buscarHechosPorTextoHandler);
        app.post("/solicitudes", HechoController::crearSolicitudHandler);
        app.post("/hechos/{idHecho}/reportes", HechoController::reportarHechoHandler);


    }

    private static Fuente obtenerFuenteDeContribuciones() {

        TipoFuente tipo = TipoFuente.DINAMICA;
        RepositorioFuentes repositorioFuentes = RepositorioFuentes.get();

        Optional<Fuente> fuenteOpt = repositorioFuentes.findByTipoFuente(tipo);

        if (fuenteOpt.isPresent()) {
            return fuenteOpt.get();
        } else {

            Fuente nuevaFuente = new Fuente();
            nuevaFuente.setTipoFuente(tipo);
            repositorioFuentes.save(nuevaFuente);
            return nuevaFuente;
        }

    }

    private static void consultarHechosHandler(Context ctx) {

        List<Hecho> hechos = repositorioHechos.findAll();
        ctx.json(hechos);

    }

    private static void consultarHechosParaMapaHandler(Context ctx) {
        // Llama al nuevo método optimizado
        List<HechoParaMapaDTO> hechosParaMapa = repositorioHechos.obtenerHechosParaMapa();
        ctx.json(hechosParaMapa);
    }

    private static void consultarHechoHandler(Context ctx) {

        Long idHecho = Long.parseLong(ctx.pathParam("idHecho"));
        Hecho hecho = repositorioHechos.obtenerPorId(idHecho);

        if (hecho != null) {
            ctx.json(hecho);
        } else {
            ctx.status(404).result("Hecho no encontrado para el ID: " + idHecho);
        }


    }

    private static void crearSolicitudHandler(Context ctx) {
        Map<String, String> body = ctx.bodyAsClass(Map.class);

        try {
            Long idHecho = Long.parseLong(body.get("id_hecho"));
            String descripcion = body.get("descripcion");

            RepositorioHechos repoHechos = RepositorioHechos.getInstancia();
            RepositorioSolicitudes repoSols = RepositorioSolicitudes.get();

            // Buscar el Hecho
            Optional<Hecho> hechoOpt = repoHechos.findById(idHecho);
            if (hechoOpt.isEmpty()) {
                ctx.status(HttpStatus.NOT_FOUND).json("Hecho no encontrado");
                return;
            }
            Hecho hecho = hechoOpt.get();
            Cuenta solicitante = null; // TODO: Implementar login


            SolicitudEliminacion solicitud = new SolicitudEliminacion(
                    descripcion,
                    LocalDate.now(),
                    solicitante,
                    hecho
            );

            repoSols.guardar(solicitud);

            ctx.status(HttpStatus.CREATED).json(solicitud.toMap());

        } catch (NumberFormatException e) {
            ctx.status(HttpStatus.BAD_REQUEST).json("id_hecho debe ser un número");
        } catch (Exception e) {
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).json("Error al crear la solicitud");
            e.printStackTrace();
        }
    }

    private static void consultarSolicitudesDeUnHechoHandler(Context ctx) {
        Long idHecho = Long.parseLong(ctx.pathParam("idHecho"));
        Hecho hecho = repositorioHechos.obtenerPorId(idHecho);
        if (hecho == null) {
            ctx.status(HttpStatus.NOT_FOUND).result("Hecho no encontrado.");
            return;
        }

        // Usamos tu método 'obtenerPorHecho'
        List<SolicitudEliminacion> solicitudes = repositorioSolicitudes.obtenerPorHecho(hecho);

        // Convertimos a DTOs
        ctx.json(solicitudes.stream().map(SolicitudEliminacion::toMap).collect(Collectors.toList()));
    }

    private static void reportarHechoHandler(Context ctx) {
        String hechoId = ctx.pathParam("idHecho");
        //TODO LOGICA DE REPORTAR HECHO
        ctx.status(HttpStatus.NOT_IMPLEMENTED).result("Funcionalidad de reporte no implementada.");
    }

    private static void buscarHechosPorTextoHandler(Context ctx) {
        // 1. Obtener el parámetro de consulta "texto"
        String textoBusqueda = ctx.queryParam("texto");

        List<Hecho> hechosEncontrados = repositorioHechos.buscarPorTextoLibre(textoBusqueda);

        ctx.json(hechosEncontrados);
        ctx.status(HttpStatus.OK);
    }
}
