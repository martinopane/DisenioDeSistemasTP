package presentacion.Api.publica;

import Middlewares.AuthMiddleware; // Asegúrate de importar esto
import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import io.javalin.http.UploadedFile;
import io.javalin.http.UnauthorizedResponse; // Importar
import jakarta.persistence.EntityManager;
import modelo.Agregador.ClienteCargador;
import modelo.Colecciones.*;
import modelo.Colecciones.Fuentes.TipoFuente;
import modelo.SolicitudEliminacion.SolicitudEliminacion;
import persistencia.JPAUtil;
import persistencia.RepositorioCuentas;
import persistencia.RepositorioHechos;
import persistencia.RepositorioSolicitudes;
import modelo.Agregador.Agregador;
import presentacion.Api.administrativa.SolicitudDTO;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public class HechoController {

    private static final RepositorioHechos repositorioHechos = RepositorioHechos.getInstancia();
    private static final RepositorioSolicitudes repositorioSolicitudes = RepositorioSolicitudes.getSolicitudInstancia();
    private static final RepositorioCuentas repositorioCuentas = RepositorioCuentas.getInstancia();

    public static void addRoutes(Javalin app) {
        app.get("/api/hechos", HechoController::consultarHechosHandler);
        app.get("/api/hechos/mapa", HechoController::consultarHechosParaMapaHandler);

        app.get("/api/hechos/filtrar", HechoController::buscarHechosConFiltrosHandler);

        // Rutas que requieren autenticación
        app.get("/api/hechos/mis-hechos", HechoController::consultarMisHechosHandler);

        app.get("/api/hechos/buscar", HechoController::buscarHechosPorTextoHandler);
        app.get("/api/multimedia/{id}", HechoController::obtenerMultimediaHandler);
        app.get("/api/ubicacion/lookup", HechoController::lookupUbicacionHandler);
        app.get("/api/hechos/{idHecho}", HechoController::consultarHechoHandler);

        app.put("/api/hechos/{idHecho}", HechoController::modificarHechoHandler);
        app.post("/api/hechos/{idHecho}/reportes", HechoController::reportarHechoHandler);
        app.get("/api/solicitudes", HechoController::listarSolicitudesHandler);
        app.post("/api/solicitudes", HechoController::crearSolicitudHandler);
        app.post("/api/hechos", HechoController::crearHechoHandler);
    }

    private static void listarSolicitudesHandler(Context ctx) {
        RepositorioSolicitudes repo = RepositorioSolicitudes.get();
        List<SolicitudEliminacion> solicitudes = repo.listAll();

        List<SolicitudDTO> dtos = solicitudes.stream()
                .map(SolicitudDTO::new)
                .collect(Collectors.toList());

        ctx.json(dtos);
    }

    private static void consultarHechosHandler(Context ctx) {
        try {
            String paginaRaw = ctx.queryParam("page");
            String limiteRaw = ctx.queryParam("limit");
            String orden = ctx.queryParam("sort");

            List<Hecho> hechos;

            if(paginaRaw == null && limiteRaw == null) {
                hechos = repositorioHechos.findAll();
            }
            else if(paginaRaw != null && limiteRaw != null) {
                int pagina = ctx.queryParamAsClass("page", Integer.class)
                        .check(p -> p > 0, "page debe ser > 0")
                        .get();

                int limite = ctx.queryParamAsClass("limit", Integer.class)
                        .check(l -> l > 0, "limit debe ser > 0")
                        .get();


                hechos = repositorioHechos.buscarPaginados(pagina, limite, orden);
            } else {
                ctx.status(HttpStatus.BAD_REQUEST)
                        .result("Debe enviar page y limit juntos, o ninguno");
                return;
            }


            List<Map<String, Object>> respuesta = new ArrayList<>();
            if (hechos != null) {
                for (Hecho h : hechos) {
                    respuesta.add(h.toMap());
                }
            }
            ctx.json(respuesta);


        } catch (Exception e) {
            e.printStackTrace();
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).result("Error al obtener hechos");
        }
    }

    private static void consultarHechosParaMapaHandler(Context ctx) {
        List<HechoParaMapaDTO> hechosParaMapa = repositorioHechos.obtenerHechosParaMapa();
        ctx.json(hechosParaMapa);
    }


    private static void consultarHechoHandler(Context ctx) {
        try {
            Long idHecho = Long.parseLong(ctx.pathParam("idHecho"));
            Hecho hecho = repositorioHechos.obtenerPorId(idHecho);
            if (hecho != null) {

                ctx.json(hecho.toMap());
            } else {
                ctx.status(HttpStatus.NOT_FOUND).result("Hecho no encontrado");
            }
        } catch (NumberFormatException e) {
            ctx.status(HttpStatus.BAD_REQUEST).result("ID inválido");
        } catch (Exception e) {
            e.printStackTrace();
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).result("Error interno al serializar hecho");
        }
    }

    private static void modificarHechoHandler(Context ctx) {

        AuthMiddleware.validarToken(ctx);

        EntityManager em = JPAUtil.getEntityManager();
        try {
            Long idHecho = Long.parseLong(ctx.pathParam("idHecho"));
            Map<String, Object> body = ctx.bodyAsClass(Map.class);

            Cuenta cuentaUsuario = ctx.attribute("usuario");
            if (cuentaUsuario == null) throw new UnauthorizedResponse("Usuario no identificado");

            if (cuentaUsuario.getContribuyente() == null) {
                ctx.status(HttpStatus.FORBIDDEN).result("No tienes perfil de contribuyente.");
                return;
            }

            em.getTransaction().begin();
            Hecho hecho = em.find(Hecho.class, idHecho);

            if (hecho == null) {
                em.getTransaction().rollback();
                ctx.status(HttpStatus.NOT_FOUND).result("Hecho no encontrado");
                return;
            }

            Contribuyente duenoHecho = hecho.getContribuyente();
            Contribuyente solicitante = cuentaUsuario.getContribuyente();

            if (duenoHecho == null || !duenoHecho.getId().equals(solicitante.getId())) {
                em.getTransaction().rollback();
                ctx.status(HttpStatus.FORBIDDEN).result("No eres el autor de este hecho.");
                return;
            }

            if (!hecho.esEditable()) {
                em.getTransaction().rollback();
                ctx.status(HttpStatus.FORBIDDEN).result("El plazo de edición ha expirado.");
                return;
            }

            if (body.containsKey("titulo")) hecho.setTitulo((String) body.get("titulo"));
            if (body.containsKey("descripcion")) hecho.setDescripcion((String) body.get("descripcion"));

            hecho.setEstado(EstadoHecho.PENDIENTE);

            em.merge(hecho);
            em.getTransaction().commit();

            ctx.status(HttpStatus.OK).json(hecho.toMap());

        } catch (UnauthorizedResponse e) {
            throw e;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).result("Error interno");
        } finally {
            em.close();
        }
    }

    private static void consultarMisHechosHandler(Context ctx) {
        AuthMiddleware.validarToken(ctx);
        Cuenta cuenta = ctx.attribute("usuario");

        if (cuenta == null) throw new UnauthorizedResponse("Usuario no identificado");
        if (cuenta.getContribuyente() == null) {
            System.out.println(" [API MisHechos] Usuario " + cuenta.getUser() + " sin contribuyente.");
            ctx.json(new ArrayList<>());
            return;
        }

        Long idContribuyente = cuenta.getContribuyente().getId();
        System.out.println("[API MisHechos] Consultando hechos para ID Contribuyente: " + idContribuyente);


        List<Hecho> misHechos = RepositorioHechos.getInstancia().buscarPorContribuyente(idContribuyente);

        System.out.println("[API MisHechos] La BD devolvió " + misHechos.size() + " registros.");

        if (misHechos.isEmpty()) {
            System.out.println(" [API MisHechos] Lista vacía. Ejecutando escaneo manual de emergencia...");
            List<Hecho> todos = RepositorioHechos.getInstancia().findAll();
            long encontradosManual = todos.stream()
                    .filter(h -> h.getContribuyente() != null && h.getContribuyente().getId().equals(idContribuyente))
                    .count();
            System.out.println(" [API MisHechos] Escaneo manual encontró: " + encontradosManual + " coincidencia(s).");
        }

        List<Map<String, Object>> respuesta = new ArrayList<>();
        for (Hecho h : misHechos) {
            respuesta.add(h.toMap());
        }
        ctx.json(respuesta);

    }
    private static void crearSolicitudHandler(Context ctx) {
        // Validamos token para saber quién pide eliminar (opcional, pero recomendado)
        AuthMiddleware.validarToken(ctx);

        Map<String, String> body = ctx.bodyAsClass(Map.class);
        try {
            Long idHecho = Long.parseLong(body.get("id_hecho"));
            String descripcion = body.get("descripcion");
            Cuenta solicitante = ctx.attribute("usuario");

            Optional<Hecho> hechoOpt = repositorioHechos.findById(idHecho);
            if (hechoOpt.isEmpty()) {
                ctx.status(HttpStatus.NOT_FOUND).json("Hecho no encontrado");
                return;
            }

            SolicitudEliminacion solicitud = new SolicitudEliminacion(
                    descripcion,
                    LocalDate.now(),
                    solicitante,
                    hechoOpt.get()
            );

            repositorioSolicitudes.guardar(solicitud);
            ctx.status(HttpStatus.CREATED).json(solicitud.toMap());
            ctx.json(Map.of(
                    "mensaje", "Solicitud creada",
                    "estado", solicitud.getEstado().getNombre()
            ));

        } catch (Exception e) {
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).json("Error al crear solicitud");
            e.printStackTrace();
        }
    }


    private static void reportarHechoHandler(Context ctx) {
        ctx.status(HttpStatus.NOT_IMPLEMENTED).result("No implementado");
    }

    private static void buscarHechosPorTextoHandler(Context ctx) {
        String texto = ctx.queryParam("texto");
        ctx.json(repositorioHechos.buscarPorTextoLibre(texto));
    }

    private static void lookupUbicacionHandler(Context ctx) {
        try {
            Double lat = Double.parseDouble(ctx.queryParam("lat"));
            Double lon = Double.parseDouble(ctx.queryParam("lon"));
            Ubicacion u = ExternalUbicacion.getInstancia().obtenerUbicacionNormalizada(lat, lon);
            ctx.json(Map.of("pais", u.getPais()!=null?u.getPais():"", "provincia", u.getProvincia()!=null?u.getProvincia():"", "localidad", u.getLocalidad()!=null?u.getLocalidad():""));
        } catch(Exception e) {
            ctx.status(HttpStatus.BAD_REQUEST);
        }
    }

    private static void crearHechoHandler(Context ctx) {

        // 1. Validar token (si hay)
        AuthMiddleware.validarTokenOpcional(ctx);

        try {
            Map<String, String> campos = new HashMap<>();
            ctx.formParamMap().forEach((k, v) -> {
                if (v != null && !v.isEmpty()) campos.put(k, v.get(0));
            });

            List<UploadedFile> uploads = ctx.uploadedFiles("archivos");
            List<ClienteCargador.ArchivoMemoria> archivosEnMemoria = new ArrayList<>();
            for (UploadedFile upload : uploads) {
                byte[] bytes = upload.content().readAllBytes();
                archivosEnMemoria.add(new ClienteCargador.ArchivoMemoria(upload.filename(), bytes));
            }

            ClienteCargador cliente = new ClienteCargador();
            Map<String, Object> camposObj = new HashMap<>(campos);

            // Llamada al cargador externo
            Hecho hechoCreado = cliente.publicarHecho(camposObj, archivosEnMemoria);

            // Asignar contenido multimedia
            List<ContenidoMultimedia> multimedias = hechoCreado.getContenidosMultimedia();
            if (multimedias != null) {
                for (int i = 0; i < multimedias.size(); i++) {
                    if (i < archivosEnMemoria.size()) {
                        multimedias.get(i).setDatos(archivosEnMemoria.get(i).contenido);
                    }
                }
            }

            // --- AQUÍ EMPIEZA EL DIAGNÓSTICO ---
            String valorAnonimo = campos.get("esAnonimo");
            boolean esAnonimo = Boolean.parseBoolean(valorAnonimo);

            System.out.println("📝 [CREAR HECHO] Recibido 'esAnonimo': " + valorAnonimo + " (Interpretado como: " + esAnonimo + ")");

            hechoCreado.setAnonimo(esAnonimo);

            Cuenta cuentaEncontrada = ctx.attribute("usuario");

            if (cuentaEncontrada != null && cuentaEncontrada.getContribuyente() != null) {
                System.out.println("👤 [CREAR HECHO] Usuario identificado: " + cuentaEncontrada.getUser() + " (ID Contrib: " + cuentaEncontrada.getContribuyente().getId() + ")");

                hechoCreado.setOrigen(Origen.CONTRIBUYENTE);

                if (!esAnonimo) {
                    hechoCreado.setContribuyente(cuentaEncontrada.getContribuyente());
                    System.out.println("✅ [CREAR HECHO] Asignando dueño: " + cuentaEncontrada.getContribuyente().getNombre());
                } else {
                    hechoCreado.setContribuyente(null);
                    System.out.println("🕵️ [CREAR HECHO] El usuario pidió ser ANÓNIMO. Se guarda SIN dueño.");
                }
            } else {
                System.out.println("⚠️ [CREAR HECHO] No hay usuario autenticado (o no tiene contribuyente). Se guarda como Anónimo.");
                if (!esAnonimo) {
                    throw new UnauthorizedResponse("Debes estar logueado para crear un hecho no anónimo.");
                }
                hechoCreado.setOrigen(Origen.CONTRIBUYENTE);
                hechoCreado.setContribuyente(null);
            }

            Agregador.getInstancia().agregarHecho(hechoCreado);
            ctx.status(HttpStatus.CREATED).json(hechoCreado);

        } catch (UnauthorizedResponse e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).json("Error creando hecho: " + e.getMessage());
        }
    }

    private static void obtenerMultimediaHandler(Context ctx) {

        EntityManager em = JPAUtil.getEntityManager();
        try {
            Long id = Long.parseLong(ctx.pathParam("id"));
            ContenidoMultimedia media = em.find(ContenidoMultimedia.class, id);
            if (media != null && media.getDatos() != null) {
                // Podrías detectar mimeType real, aquí hardcodeamos jpeg o similar
                ctx.contentType("image/jpeg");
                ctx.result(media.getDatos());
            } else {
                ctx.status(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR);
        } finally {
            em.close();
        }
    }


    private static void buscarHechosConFiltrosHandler(Context ctx) {
        try {

            String categoria = ctx.queryParam("categoria");
            String provincia = ctx.queryParam("provincia");


            String origenStr = ctx.queryParam("origen");
            Origen origen = null;
            if (origenStr != null && !origenStr.trim().isEmpty()) {
                try {

                    origen = Origen.valueOf(origenStr.trim().toUpperCase());
                } catch (IllegalArgumentException e) {
                    System.err.println("❌ [HechoController] Error parseando Origen: " + origenStr);
                }
            }


            String tipoFuenteStr = ctx.queryParam("tipoFuente");
            TipoFuente tipoFuente = null;
            if (tipoFuenteStr != null && !tipoFuenteStr.trim().isEmpty()) {
                try {
                    tipoFuente = TipoFuente.valueOf(tipoFuenteStr.trim().toUpperCase());
                } catch (IllegalArgumentException e) {
                    System.err.println("❌ [HechoController] Error parseando TipoFuente: " + tipoFuenteStr);
                }
            }

            Boolean soloRegistrados = ctx.queryParamAsClass("soloRegistrados", Boolean.class).getOrDefault(null);
            Boolean esAnonimo = ctx.queryParamAsClass("esAnonimo", Boolean.class).getOrDefault(null);


            System.out.println("🔍 [Filtros] Origen: " + origen + " | TipoFuente: " + tipoFuente + " | SoloReg: " + soloRegistrados);

            LocalDate fRepD = parsearFecha(ctx.queryParam("fechaReporteDesde"));
            LocalDate fRepH = parsearFecha(ctx.queryParam("fechaReporteHasta"));
            LocalDate fHechoD = parsearFecha(ctx.queryParam("fechaAcontecimientoDesde"));
            LocalDate fHechoH = parsearFecha(ctx.queryParam("fechaAcontecimientoHasta"));
            Double lat = parseDoubleSeguro(ctx.queryParam("lat"));
            Double lon = parseDoubleSeguro(ctx.queryParam("lon"));

            List<Hecho> resultados = repositorioHechos.buscarConFiltros(
                    categoria, fRepD, fRepH, fHechoD, fHechoH,
                    lat, lon, provincia,
                    tipoFuente, origen, soloRegistrados
            );


            List<Map<String, Object>> respuestaJson = new ArrayList<>();
            for (Hecho h : resultados) {
                respuestaJson.add(h.toMap());
            }
            ctx.json(respuestaJson);

        } catch (Exception e) {
            e.printStackTrace();
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).result("Error interno: " + e.getMessage());
        }
    }


    private static Double parseDoubleSeguro(String s) {
        return (s != null && !s.trim().isEmpty()) ? Double.parseDouble(s) : null;
    }

    private static LocalDate parsearFecha(String fechaStr) {
        if (fechaStr == null || fechaStr.trim().isEmpty()) {
            return null;
        }
        return LocalDate.parse(fechaStr);
    }
}