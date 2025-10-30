package presentacion.Api;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import io.javalin.http.UploadedFile;
import jakarta.persistence.EntityManager;

import logica.ContenidoMultimedia;
import logica.Cuenta;
import logica.Fuentes.Fuente;
import logica.Hecho;
import logica.Fuentes.TipoFuente;
import logica.SolicitudEliminacion.SolicitudEliminacion;

import persistencia.JPAUtil;
import persistencia.RepositorioFuentes;
import persistencia.RepositorioHechos;
import persistencia.RepositorioSolicitudes;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class HechoController {

    private static final RepositorioHechos repositorioHechos = RepositorioHechos.getInstancia();
    private static final RepositorioSolicitudes repositorioSolicitudes = RepositorioSolicitudes.getSolicitudInstancia();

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
        app.get("/hechos/{idHecho}/solicitudes", HechoController::consultarSolicitudesEliminacionHandler);
        app.get("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::consultarSolicitudEliminacionHandler);
        app.post("/hechos/{idHecho}/solicitudes", HechoController::crearSolicitudEliminacionHandler);
        app.patch("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::modificarSolicitudEliminacionHandler);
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
        Cuenta solicitante; // Usando el placeholder de logica.Cuenta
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
        String accion = (String) body.get("accion"); // "aprobar" o "rechazar"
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
        String titulo = ctx.formParam("titulo");
        String descripcion = ctx.formParam("descripcion");
        String fechaHechoStr = ctx.formParam("fechaHecho");

        if (titulo == null || descripcion == null || fechaHechoStr == null) {
            ctx.status(400).result("Faltan parámetros obligatorios: titulo, descripcion, fechaHecho (YYYY-MM-DD)");
            return;
        }

        Hecho nuevoHecho = new Hecho();
        nuevoHecho.setTitulo(titulo);
        nuevoHecho.setDescripcion(descripcion);
        nuevoHecho.setFechaHecho(LocalDate.parse(fechaHechoStr));
        nuevoHecho.setFechaCarga(LocalDate.now());


        Fuente fuenteDeCarga = obtenerFuenteDeContribuciones();
        nuevoHecho.setFuente(fuenteDeCarga);


        List<UploadedFile> archivos = ctx.uploadedFiles("archivos");
        for (UploadedFile archivo : archivos) {
            try {
                ContenidoMultimedia multimedia = new ContenidoMultimedia(
                        archivo.filename(),
                        archivo.contentType(),
                        archivo.content().readAllBytes(),
                        nuevoHecho
                );
                nuevoHecho.agregarMultimedia(multimedia);
            } catch (Exception e) {
                ctx.status(500).result("Error al leer el archivo: " + archivo.filename());
                return;
            }
        }

        repositorioHechos.save(nuevoHecho);
        ctx.status(201).json(nuevoHecho);
    }

}