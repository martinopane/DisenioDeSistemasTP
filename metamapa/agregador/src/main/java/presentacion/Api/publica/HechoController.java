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
import persistencia.RepositorioCuentas;
import persistencia.RepositorioHechos;

import persistencia.RepositorioSolicitudes;
import modelo.Agregador.Agregador;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class HechoController {

    private static final RepositorioHechos repositorioHechos = RepositorioHechos.getInstancia();
    private static final RepositorioSolicitudes repositorioSolicitudes = RepositorioSolicitudes.getSolicitudInstancia();
    private static final RepositorioCuentas repositorioCuentas = RepositorioCuentas.getInstancia();


    public static void addRoutes(Javalin app) {
        // 1. Rutas específicas
        app.get("/hechos", HechoController::consultarHechosHandler);
        app.get("/hechos/mapa", HechoController::consultarHechosParaMapaHandler);
        app.get("/api/hechos/mis-hechos", HechoController::consultarMisHechosHandler);

        // 2. Rutas de búsqueda y otras APIs
        app.get("/api/hechos/buscar", HechoController::buscarHechosPorTextoHandler);
        app.get("/api/multimedia/{id}", HechoController::obtenerMultimediaHandler);
        app.get("/api/ubicacion/lookup", HechoController::lookupUbicacionHandler);

        // 3. Rutas genéricas con ID (Wildcards)
        app.get("/hechos/{idHecho}", HechoController::consultarHechoHandler);
        app.put("/api/hechos/{idHecho}", HechoController::modificarHechoHandler);
        app.post("/hechos/{idHecho}/reportes", HechoController::reportarHechoHandler);

        // 4. Creación (POST sin ID)
        app.post("/solicitudes", HechoController::crearSolicitudHandler);
        app.post("/hechos", HechoController::crearHechoHandler);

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
        try {

            Long idHecho = Long.parseLong(ctx.pathParam("idHecho"));

            Hecho hecho = repositorioHechos.obtenerPorId(idHecho);

            if (hecho != null) {
                ctx.json(hecho);
            } else {
                ctx.status(HttpStatus.NOT_FOUND).result("Hecho no encontrado");
            }

        } catch (NumberFormatException e) {

            ctx.status(HttpStatus.BAD_REQUEST).result("ID inválido. Debe ser numérico.");
        } catch (Exception e) {
            e.printStackTrace();
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).result("Error interno del servidor");
        }
    }

    private static void modificarHechoHandler(Context ctx) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Long idHecho = Long.parseLong(ctx.pathParam("idHecho"));
            Map<String, Object> body = ctx.bodyAsClass(Map.class);


            String keycloakId = ctx.attribute("keycloak_id");

            if (keycloakId == null) {
                ctx.status(HttpStatus.UNAUTHORIZED).result("Usuario no autenticado.");
                return;
            }

            // 2. Buscar la Cuenta local vinculada a ese Keycloak ID
            Cuenta cuentaUsuario = repositorioCuentas.buscarPorKeycloakId(keycloakId);

            if (cuentaUsuario == null || cuentaUsuario.getContribuyente() == null) {
                ctx.status(HttpStatus.FORBIDDEN).result("No tienes perfil de contribuyente para editar hechos.");
                return;
            }

            em.getTransaction().begin();
            Hecho hecho = em.find(Hecho.class, idHecho);

            if (hecho == null) {
                em.getTransaction().rollback();
                ctx.status(HttpStatus.NOT_FOUND).result("Hecho no encontrado");
                return;
            }

            // 3. Validar Es el contribuyente dueño del hecho?
            Contribuyente duenoHecho = hecho.getContribuyente();
            Contribuyente solicitante = cuentaUsuario.getContribuyente();

            if (duenoHecho == null || !duenoHecho.getId().equals(solicitante.getId())) {
                em.getTransaction().rollback();
                ctx.status(HttpStatus.FORBIDDEN).result("No tienes permisos para modificar este hecho. No eres el autor.");
                return;
            }

            // 4. Validar PLAZO (Regla de negocio: 1 semana)
            if (!hecho.esEditable()) {
                em.getTransaction().rollback();
                ctx.status(HttpStatus.FORBIDDEN).result("El plazo de modificación de una semana ha expirado.");
                return;
            }

            // 5. Actualizar campos
            if (body.containsKey("titulo")) {
                hecho.setTitulo((String) body.get("titulo"));
            }
            if (body.containsKey("descripcion")) {
                hecho.setDescripcion((String) body.get("descripcion"));
            }

            hecho.setEstado(EstadoHecho.PENDIENTE);

            em.merge(hecho);
            em.getTransaction().commit();

            ctx.status(HttpStatus.OK).json(hecho);

        } catch (NumberFormatException e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            ctx.status(HttpStatus.BAD_REQUEST).result("ID inválido");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).result("Error interno al modificar el hecho");
        } finally {
            em.close();
        }
    }

    private static void consultarMisHechosHandler(Context ctx) {
        // 1. Obtener usuario del token (AuthMiddleware)
        String keycloakId = ctx.attribute("keycloak_id");
        if (keycloakId == null) {
            ctx.status(HttpStatus.UNAUTHORIZED).result("Debes iniciar sesión.");
            return;
        }

        // 2. Buscar cuenta local
        Cuenta cuenta = RepositorioCuentas.getInstancia().buscarPorKeycloakId(keycloakId);
        if (cuenta == null || cuenta.getContribuyente() == null) {

            ctx.json(new ArrayList<>());
            return;
        }

        // 3. Buscar hechos de este contribuyente
        List<Hecho> misHechos = RepositorioHechos.getInstancia()
                .buscarPorContribuyente(cuenta.getContribuyente().getId());

        ctx.json(misHechos);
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

            Hecho hechoCreado = cliente.publicarHecho(camposObject, archivosEnMemoria);


            List<ContenidoMultimedia> multimedias = hechoCreado.getContenidosMultimedia();

            if (multimedias != null) {
                for (int i = 0; i < multimedias.size(); i++) {
                    if (i < archivosEnMemoria.size()) {

                        multimedias.get(i).setDatos(archivosEnMemoria.get(i).contenido);
                    }
                }
            }

            String esAnonimoStr = campos.get("esAnonimo");
            boolean esAnonimo = Boolean.parseBoolean(esAnonimoStr);
            hechoCreado.setAnonimo(esAnonimo);

            // INTENTO 1: Obtener usuario desde el token (Lo más seguro)
            String keycloakId = ctx.attribute("keycloakId");
            if (keycloakId == null) keycloakId = ctx.attribute("keycloak_id");

            // INTENTO 2
            String idUsuarioForm = campos.get("idUsuario");

            Cuenta cuentaEncontrada = null;

            if (keycloakId != null) {
                // Prioridad: Buscar por Token
                cuentaEncontrada = RepositorioCuentas.getInstancia().buscarPorKeycloakId(keycloakId);
            } else if (idUsuarioForm != null && !idUsuarioForm.isEmpty()) {
                // Fallback: Buscar por ID enviado en el form (Solo si no hay token)
                try {
                    Long id = Long.parseLong(idUsuarioForm);
                    EntityManager em = JPAUtil.getEntityManager();
                    try {
                        cuentaEncontrada = em.find(Cuenta.class, id);
                    } finally {
                        em.close();
                    }
                } catch (NumberFormatException ignored) {}
            }

            // 5. Asignar Contribuyente si corresponde
            if (cuentaEncontrada != null && cuentaEncontrada.getContribuyente() != null) {
                if (!esAnonimo) {
                    hechoCreado.setContribuyente(cuentaEncontrada.getContribuyente());
                    hechoCreado.setOrigen(Origen.CONTRIBUYENTE);
                } else {

                    hechoCreado.setOrigen(Origen.CONTRIBUYENTE);
                    hechoCreado.setContribuyente(null);
                }
            } else {

                if (!esAnonimo) {
                    ctx.status(HttpStatus.UNAUTHORIZED).result("No se pudo identificar al usuario para un hecho no anónimo.");
                    return;
                }
                hechoCreado.setOrigen(Origen.CONTRIBUYENTE);
            }

            // 6. Guardar definitivamente en la BD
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
