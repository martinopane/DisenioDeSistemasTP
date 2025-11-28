package presentacion.Api.publica;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;

import io.javalin.http.UploadedFile;
import jakarta.persistence.EntityManager;
import modelo.Agregador.ClienteCargador;
import modelo.Colecciones.*;
import modelo.SolicitudEliminacion.SolicitudEliminacion;
import persistencia.JPAUtil;
import persistencia.RepositorioHechos;

import persistencia.RepositorioSolicitudes;
import modelo.Agregador.Agregador;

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
        app.get("/api/multimedia/{id}", HechoController::obtenerMultimediaHandler);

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
            Map<String, String> campos = new HashMap<>();
            ctx.formParamMap().forEach((k, v) -> {
                if (v != null && !v.isEmpty()) campos.put(k, v.get(0));
            });

            // 1. LEER ARCHIVOS A MEMORIA (Buffer)
            List<UploadedFile> uploads = ctx.uploadedFiles("archivos");
            List<ClienteCargador.ArchivoMemoria> archivosEnMemoria = new ArrayList<>();

            for (UploadedFile upload : uploads) {
                // Leemos el stream completo a un array de bytes
                byte[] bytes = upload.content().readAllBytes();
                archivosEnMemoria.add(new ClienteCargador.ArchivoMemoria(upload.filename(), bytes));
            }

            // 2. LLAMAR AL MICROSERVICIO (Usando los bytes en memoria)
            ClienteCargador cliente = new ClienteCargador();
            Map<String, Object> camposObject = new HashMap<>(campos);

            // El microservicio nos devuelve el Hecho con IDs, Fechas, etc. (pero SIN bytes de imagen)
            Hecho hechoCreado = cliente.publicarHecho(camposObject, archivosEnMemoria);


            List<ContenidoMultimedia> multimedias = hechoCreado.getContenidosMultimedia();

            if (multimedias != null) {
                for (int i = 0; i < multimedias.size(); i++) {
                    if (i < archivosEnMemoria.size()) {
                        // Aquí guardamos la imagen real en el objeto que irá a la BD
                        multimedias.get(i).setDatos(archivosEnMemoria.get(i).contenido);
                    }
                }
            }

            String idUsuarioStr = campos.get("idUsuario");
            String esAnonimoStr = campos.get("esAnonimo");
            boolean esAnonimo = Boolean.parseBoolean(esAnonimoStr);

            // Seteamos el flag en el hecho
            hechoCreado.setAnonimo(esAnonimo);

            if (idUsuarioStr != null && !idUsuarioStr.isEmpty()) {
                EntityManager em = JPAUtil.getEntityManager();
                try {
                    Long idUsuario = Long.parseLong(idUsuarioStr);
                    Cuenta cuenta = em.find(Cuenta.class, idUsuario);

                    // Si encontramos la cuenta
                    if (cuenta != null) {

                        if (!esAnonimo) {
                            hechoCreado.setContribuyente(cuenta.getContribuyente());
                            hechoCreado.setOrigen(Origen.CONTRIBUYENTE);
                        }
                    }
                } catch (NumberFormatException e) {
                    System.out.println("ID Usuario no válido: " + idUsuarioStr);
                } catch (Exception ex) {
                    ex.printStackTrace();
                } finally {
                    em.close();
                }
            }


            Agregador.getInstancia().agregarHecho(hechoCreado);

            ctx.status(HttpStatus.CREATED).json(hechoCreado);

        } catch (Exception e) {
            e.printStackTrace();
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).json("Error procesando el hecho: " + e.getMessage());
        }
    }

    private static void obtenerMultimediaHandler(Context ctx) {
        String idStr = ctx.pathParam("id");
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Long id = Long.parseLong(idStr);
            ContenidoMultimedia media = em.find(ContenidoMultimedia.class, id);

            if (media != null && media.getHecho() != null) {
                // Asumimos JPEG por defecto, o puedes guardar el mimeType en BD
                ctx.contentType("image/jpeg");
                ctx.result(media.getDatos());
            } else {
                ctx.status(HttpStatus.NOT_FOUND).result("Imagen no encontrada");
            }
        } catch (NumberFormatException e) {
            ctx.status(HttpStatus.BAD_REQUEST).result("ID inválido");
        } catch (Exception e) {
            e.printStackTrace();
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR);
        } finally {
            em.close();
        }
    }

}
