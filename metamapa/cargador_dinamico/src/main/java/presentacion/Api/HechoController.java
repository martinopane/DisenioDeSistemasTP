package presentacion.Api;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import io.javalin.http.NotFoundResponse;
import io.javalin.http.UploadedFile;
import jakarta.persistence.EntityManager;

import logica.*; // Importamos todo logica
import logica.Fuentes.Fuente;
import logica.Fuentes.TipoFuente;
import logica.SolicitudEliminacion.SolicitudEliminacion;

import persistencia.*; // Importamos todo persistencia

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class HechoController {

    private static final RepositorioHechos repositorioHechos = RepositorioHechos.getInstancia();
    private static final RepositorioSolicitudes repositorioSolicitudes = RepositorioSolicitudes.getSolicitudInstancia();
    private static RepositorioContenidoMultimedia repoMultimedia = new RepositorioContenidoMultimedia();
    private static RepositorioCategorias repoCategorias = RepositorioCategorias.getInstancia();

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
    public static void addRoutes(Javalin app) {
        app.post("/hechos", HechoController::crearHechoConMultimedia);
        app.put("/hechos/{id}", HechoController::modificarHecho);
        app.get("/hechos/{idHecho}/solicitudes", HechoController::consultarSolicitudesEliminacionHandler);
        app.get("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::consultarSolicitudEliminacionHandler);
        app.post("/hechos/{idHecho}/solicitudes", HechoController::crearSolicitudEliminacionHandler);
        app.patch("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::modificarSolicitudEliminacionHandler);
        app.get("/api/multimedia/{id}", HechoController::getContenidoMultimedia);
        app.get("/api/hechos", HechoController::consultarHechosHandler);
    }

    private static void consultarHechosHandler(Context ctx) {

        List<Hecho> hechos = repositorioHechos.findAll();
        ctx.json(hechos);
        ctx.status(HttpStatus.OK);
    }


    private static void consultarSolicitudesEliminacionHandler(Context ctx) {
        Long idHecho = Long.parseLong(ctx.pathParam("idHecho"));
        Hecho hecho = repositorioHechos.obtenerPorId(idHecho);
        if (hecho == null) {
            ctx.status(HttpStatus.NOT_FOUND).result("Hecho no encontrado.");
            return;
        }
        List<SolicitudEliminacion> solicitudes = repositorioSolicitudes.obtenerPorHecho(hecho);
        ctx.json(solicitudes);
    }

    private static void consultarSolicitudEliminacionHandler(Context ctx) {
        Long idSolicitud = Long.parseLong(ctx.pathParam("idSolicitudEliminacion"));
        Optional<SolicitudEliminacion> solicitudOpt = repositorioSolicitudes.obtenerPorId(idSolicitud);

        if (solicitudOpt.isEmpty()) {
            ctx.status(HttpStatus.NOT_FOUND).result("Solicitud no encontrada.");
            return;
        }

        Long idHecho = Long.parseLong(ctx.pathParam("idHecho"));
        if (!solicitudOpt.get().getHecho().getId().equals(idHecho)) {
            ctx.status(HttpStatus.BAD_REQUEST).result("La solicitud no pertenece al hecho indicado.");
            return;
        }

        ctx.json(solicitudOpt.get());
    }

    private static void crearSolicitudEliminacionHandler(Context ctx) {
        Long idHecho = Long.parseLong(ctx.pathParam("idHecho"));
        Hecho hecho = RepositorioHechos.getInstancia().obtenerPorId(idHecho);

        if (hecho == null) {
            ctx.status(HttpStatus.NOT_FOUND).result("Hecho no encontrado.");
            return;
        }

        Map<String, Object> body = ctx.bodyAsClass(Map.class);
        String descripcion = (String) body.get("descripcion");
        Integer idSolicitanteInt = (Integer) body.get("id_solicitante");

        if (idSolicitanteInt == null) {
            ctx.status(HttpStatus.BAD_REQUEST).result("El 'id_solicitante' es requerido en el cuerpo del JSON.");
            return;
        }
        long idSolicitante = idSolicitanteInt.longValue();

        EntityManager em = JPAUtil.getEntityManager();
        Cuenta solicitante;
        try {
            solicitante = em.find(Cuenta.class, idSolicitante);
        } finally {
            em.close();
        }

        if (solicitante == null) {
            ctx.status(HttpStatus.BAD_REQUEST).result("La cuenta del solicitante no existe.");
            return;
        }

        SolicitudEliminacion nuevaSolicitud = new SolicitudEliminacion(descripcion, LocalDate.now(), solicitante, hecho);
        repositorioSolicitudes.guardar(nuevaSolicitud);
        ctx.status(HttpStatus.CREATED).json(nuevaSolicitud);
    }

    private static void modificarSolicitudEliminacionHandler(Context ctx) {
        Long idSolicitud = Long.parseLong(ctx.pathParam("idSolicitudEliminacion"));
        Optional<SolicitudEliminacion> solicitudOpt = repositorioSolicitudes.obtenerPorId(idSolicitud);

        if (solicitudOpt.isEmpty()) {
            ctx.status(HttpStatus.NOT_FOUND).result("Solicitud no encontrada.");
            return;
        }

        SolicitudEliminacion solicitud = solicitudOpt.get();

        Long idHecho = Long.parseLong(ctx.pathParam("idHecho"));
        if (!solicitud.getHecho().getId().equals(idHecho)) {
            ctx.status(HttpStatus.BAD_REQUEST).result("La solicitud no pertenece al hecho indicado.");
            return;
        }

        Map<String, Object> body = ctx.bodyAsClass(Map.class);
        String accion = (String) body.get("accion");
        Integer idAdminInt = (Integer) body.get("id_admin");

        if (idAdminInt == null || accion == null) {
            ctx.status(HttpStatus.BAD_REQUEST).result("La 'accion' (aprobar/rechazar) y el 'id_admin' son requeridos.");
            return;
        }

        EntityManager em = JPAUtil.getEntityManager();
        Cuenta admin;
        try {
            admin = em.find(Cuenta.class, idAdminInt.longValue());
        } finally {
            em.close();
        }

        if (admin == null || !admin.getEsAdministrador()) {
            ctx.status(HttpStatus.FORBIDDEN).result("Usuario no autorizado para esta acción.");
            return;
        }

        if ("aprobar".equalsIgnoreCase(accion)) {
            solicitud.aceptar(admin);
        } else if ("rechazar".equalsIgnoreCase(accion)) {
            solicitud.rechazar(admin);
        } else {
            ctx.status(HttpStatus.BAD_REQUEST).result("La acción debe ser 'aprobar' o 'rechazar'.");
            return;
        }

        repositorioSolicitudes.actualizar(solicitud);
        ctx.status(HttpStatus.OK).json(solicitud);
    }



    public static void crearHechoConMultimedia(Context ctx) {

        // 1. Obtener parámetros del formulario
        String titulo = ctx.formParam("titulo");
        String descripcion = ctx.formParam("descripcion");
        String fechaHechoStr = ctx.formParam("fechaHecho");
        String latitudStr = ctx.formParam("latitud");
        String longitudStr = ctx.formParam("longitud");
        String categoriaNombre = ctx.formParam("categoriaNombre");
        String idUsuarioStr = ctx.formParam("idUsuario");
        String esAnonimoStr = ctx.formParam("esAnonimo");


        if (titulo == null || fechaHechoStr == null || latitudStr == null || longitudStr == null || categoriaNombre == null) {
            ctx.status(400).result("Faltan parámetros obligatorios: titulo, fechaHecho, latitud, longitud, categoriaNombre");
            return;
        }

        try {
            // 2. Crear objetos (sin persistirlos aún)
            Double latitud = Double.parseDouble(latitudStr);
            Double longitud = Double.parseDouble(longitudStr);

            Ubicacion ubicacion = new Ubicacion();
            ubicacion.setLatitud(latitud);
            ubicacion.setLongitud(longitud);

            Categoria categoria = repoCategorias.buscarONueva(categoriaNombre);
            if (categoria == null) {
                categoria = new Categoria();
                categoria.setNombre(categoriaNombre);

            }

            // 3. Crear el Hecho (sin fuente asignada aún)
            Hecho nuevoHecho = new Hecho();
            nuevoHecho.setTitulo(titulo);
            nuevoHecho.setDescripcion(descripcion);
            nuevoHecho.setFechaHecho(LocalDate.parse(fechaHechoStr));
            nuevoHecho.setFechaCarga(LocalDate.now());
            nuevoHecho.setUbicacion(ubicacion);
            nuevoHecho.setCategoria(categoria);
            nuevoHecho.setOrigen(Origen.CONTRIBUYENTE);
            nuevoHecho.setEstado(EstadoHecho.PENDIENTE);

            nuevoHecho.setVisible(true);
            nuevoHecho.setAnonimo(false);

            // 4. Procesar archivos (la relación Hecho <-> ContenidoMultimedia tiene Cascade.ALL)
            List<UploadedFile> archivos = ctx.uploadedFiles("archivos");
            for (UploadedFile archivo : archivos) {
                ContenidoMultimedia multimedia = new ContenidoMultimedia(
                        archivo.filename(),
                        archivo.contentType(),
                        archivo.content().readAllBytes(),
                        nuevoHecho
                );
                nuevoHecho.agregarMultimedia(multimedia);
            }


            repositorioHechos.saveConFuente(nuevoHecho, TipoFuente.DINAMICA);

            ctx.status(201).json(nuevoHecho);

        } catch (NumberFormatException e) {
            ctx.status(400).result("Latitud y Longitud deben ser números válidos.");
        } catch (Exception e) {
            ctx.status(500).result("Error interno al procesar el hecho: " + e.getMessage());
            e.printStackTrace(); // Imprime el stack trace en los logs del contenedor
        }
    }

    public static void modificarHecho(Context ctx) {
        Long idHecho = Long.parseLong(ctx.pathParam("id"));

        // Obtenemos JSON del body
        Map<String, Object> body = ctx.bodyAsClass(Map.class);
        String titulo = (String) body.get("titulo");
        String descripcion = (String) body.get("descripcion");
        Number idUsuarioNum = (Number) body.get("idUsuario"); // El usuario que intenta editar

        Hecho hecho = repositorioHechos.obtenerPorId(idHecho);
        if (hecho == null) {
            ctx.status(HttpStatus.NOT_FOUND).result("Hecho no encontrado.");
            return;
        }

        // 1. Validar que el usuario sea el dueño
        if (idUsuarioNum == null || hecho.getContribuyente() == null || !hecho.getContribuyente().getId().equals(idUsuarioNum.longValue())) {
            ctx.status(HttpStatus.FORBIDDEN).result("No tienes permiso para editar este hecho.");
            return;
        }

        // 2. Validar plazo de 1 semana
        long dias = ChronoUnit.DAYS.between(hecho.getFechaCarga(), LocalDate.now());
        if (dias > 7) {
            ctx.status(HttpStatus.BAD_REQUEST).result("El plazo de modificación (1 semana) ha expirado.");
            return;
        }

        // 3. Aplicar cambios y volver a estado PENDIENTE para revisión
        if (titulo != null) hecho.setTitulo(titulo);
        if (descripcion != null) hecho.setDescripcion(descripcion);

        hecho.setEstado(EstadoHecho.PENDIENTE); // Sujeto a nueva revisión

        // Guardamos (usando JPA directo o repositorio)
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(hecho);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }

        ctx.json(hecho);
    }

    public static void getContenidoMultimedia(Context ctx) {
        long id = ctx.pathParamAsClass("id", Long.class).get();
        ContenidoMultimedia media = repoMultimedia.findById(id);

        if (media == null) {
            throw new NotFoundResponse("Multimedia no encontrada con ID: " + id);
        }

        if (media.getDatos() == null) {
            throw new NotFoundResponse("Multimedia sin datos (bytes nulos) con ID: " + id);
        }


        ctx.contentType(media.getTipoMime());


        ctx.result(media.getDatos());
    }
}