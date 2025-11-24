package presentacion.Api.publica;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;

import io.javalin.http.UploadedFile;
import modelo.Agregador.ClienteCargador;
import modelo.Colecciones.Cuenta;
import modelo.Colecciones.Hecho;
import modelo.Colecciones.Ubicacion;
import modelo.SolicitudEliminacion.SolicitudEliminacion;
import persistencia.RepositorioHechos;

import persistencia.RepositorioSolicitudes;
import modelo.Agregador.Agregador;
import modelo.Colecciones.ExternalUbicacion;

import java.time.LocalDate;
import java.util.*;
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
        app.post("/hechos", HechoController::crearHechoHandler);

        //Es para en el fron cuando creo el hecho me muestre provincia pais y no solo lat y long
        app.get("/api/ubicacion/lookup", HechoController::lookupUbicacionHandler);

    }

    private static void consultarHechosHandler(Context ctx) {
        System.out.println("--> GET /hechos solicitado. Consultando DB..."); // LOG 1
        try {
            List<Hecho> hechos = repositorioHechos.findAll();
            System.out.println("<-- Hechos encontrados: " + hechos.size()); // LOG 2

            if (hechos.isEmpty()) {
                ctx.json(new ArrayList<>());
            } else {
                ctx.json(hechos);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).json("Error al obtener hechos");
        }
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


    private static void reportarHechoHandler(Context ctx) {
        String hechoId = ctx.pathParam("idHecho");
        //TODO LOGICA DE REPORTAR HECHO
        ctx.status(HttpStatus.NOT_IMPLEMENTED).result("Funcionalidad de reporte no implementada.");
    }

    private static void buscarHechosPorTextoHandler(Context ctx) {

        String textoBusqueda = ctx.queryParam("texto");

        List<Hecho> hechosEncontrados = repositorioHechos.buscarPorTextoLibre(textoBusqueda);

        ctx.json(hechosEncontrados);
        ctx.status(HttpStatus.OK);
    }

    private static void lookupUbicacionHandler(Context ctx) {
        try {
            Double lat = Double.parseDouble(ctx.queryParam("lat"));
            Double lon = Double.parseDouble(ctx.queryParam("lon"));


            Ubicacion ubicacion = ExternalUbicacion.getInstancia().obtenerUbicacionNormalizada(lat, lon);


            ctx.json(Map.of(
                    "pais", ubicacion.getPais() != null ? ubicacion.getPais() : "Desconocido",
                    "provincia", ubicacion.getProvincia() != null ? ubicacion.getProvincia() : "Desconocido",
                    "localidad", ubicacion.getLocalidad() != null ? ubicacion.getLocalidad() : "Desconocida"
            ));
        } catch (Exception e) {
            ctx.status(HttpStatus.BAD_REQUEST).result("Coordenadas inválidas o servicio no disponible");
        }
    }

    private static void crearHechoHandler(Context ctx) {
        try {
            Map<String, String> campos = new java.util.HashMap<>();

            ctx.formParamMap().forEach((k, v) -> {
                if (v != null && !v.isEmpty()) {
                    campos.put(k, v.get(0));
                }
            });

            List<UploadedFile> archivos = ctx.uploadedFiles("archivos");
            ClienteCargador cliente = new ClienteCargador();
            Map<String, Object> camposObject = new HashMap<>(campos);
            Hecho hechoCreado = cliente.publicarHecho(camposObject, archivos);

           // En lugar de repositorioHechos.save(hechoCreado);
            Agregador.getInstancia().agregarHecho(hechoCreado);

            ctx.status(HttpStatus.CREATED).json(hechoCreado);

        } catch (Exception e) {
            e.printStackTrace();
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).json("Error procesando el hecho: " + e.getMessage());
        }
    }
}
