package presentacion.api.publica;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import io.javalin.http.UploadedFile;

import jakarta.persistence.EntityManager;
import modelo.Colecciones.ContenidoMultimedia;
import modelo.Colecciones.Cuenta;
import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Hecho;
import modelo.SolicitudEliminacion.SolicitudEliminacion;
import persistencia.JPAUtil;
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


    // Instanciamos los repositorios que vamos a necesitar
    private static final RepositorioHechos repositorioHechos = RepositorioHechos.getInstancia();
    private static final RepositorioSolicitudes repositorioSolicitudes = RepositorioSolicitudes.getSolicitudInstancia();





    private static Fuente obtenerFuenteDeContribuciones() {

        TipoFuente tipo = TipoFuente.DINAMICA; //solo gestiono los de la api publica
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


        // Operaciones CRUD sobre los hechos
        app.get("/hechos", HechoController::consultarHechosHandler);
        app.get("/hechos/{idHecho}", HechoController::consultarHechoHandler);

        // Operación PÚBLICA para crear una solicitud de eliminación

        app.post("/solicitudes", HechoController::crearSolicitudHandler);


    /*
        //================================TODO:: ESTO DEBO MOVBER AL AGREGADOR DINAMICO !!!!!!===========================
        // Agregado: Consultar solicitudes de eliminación de un hecho.
        app.get("/hechos/{idHecho}/solicitudes", HechoController::consultarSolicitudesEliminacionHandler);
        app.get("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::consultarSolicitudEliminacionHandler);
        // Generar una solicitud de eliminación a un hecho
        app.post("/hechos/{idHecho}/solicitudes", HechoController::crearSolicitudEliminacionHandler);
        // Aprobar o denegar una solicitud de eliminación de un hecho.
        app.patch("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::modificarSolicitudEliminacionHandler);

         app.post("/hechos", HechoController::crearHechoConMultimedia);

     */
//===================================================!!!!!!!!!!!!!!!!!!!!!!======================================

        // Reportar un hecho
        // ...

        app.post("/hechos/{idHecho}/reportes", HechoController::reportarHechoHandler);



    }

    private static void consultarHechosHandler(Context ctx) {

        List <Hecho> hechos = repositorioHechos.findAll();
        ctx.json(hechos);

    }
    private static void consultarHechoHandler(Context ctx) {

        Long idHecho=Long.parseLong(ctx.pathParam("idHecho"));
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

     /*  NO VA MAS ESTO ES LOGICA DE LA API ADMINISTARTIVA DEL HECHOCONTOLLER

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

    private static void crearSolicitudEliminacionHandler(Context ctx) {
        Long idHecho=Long.parseLong(ctx.pathParam("idHecho"));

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

        // Buscamos al solicitante (Cuenta) directamente usando el EntityManager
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
        Optional<SolicitudEliminacion> solicitud = repositorioSolicitudes.obtenerPorId(idSolicitud);

        if (solicitud == null) {
            ctx.status(HttpStatus.NOT_FOUND).result("Solicitud no encontrada.");
            return;
        }

        Map<String, Object> body = ctx.bodyAsClass(Map.class);
        String accion = (String) body.get("accion"); // "aprobar" o "rechazar"
        Integer idAdminInt = (Integer) body.get("id_admin");

        if (idAdminInt == null || accion == null) {
            ctx.status(HttpStatus.BAD_REQUEST).result("La 'accion' y el 'id_admin' son requeridos.");
            return;
        }

        EntityManager em = JPAUtil.getEntityManager();
        Cuenta admin;
        try {
            admin = em.find(Cuenta.class, idAdminInt.longValue());
        } finally {
            em.close();
        }

        if (admin == null || !admin.getEsAdministrador()) { // Verificamos si es admin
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
            ctx.status(400).result("Faltan parámetros obligatorios");
            return;
        }
        Hecho nuevoHecho = new Hecho();
        nuevoHecho.setTitulo(titulo);
        nuevoHecho.setDescripcion(descripcion);
        nuevoHecho.setFechaHecho(LocalDate.parse(fechaHechoStr));
        nuevoHecho.setFechaCarga(LocalDate.now());


        // 3. Asignar la Fuente correspondiente a "Contribución Pública"
        Fuente fuenteDeCarga = obtenerFuenteDeContribuciones();
        nuevoHecho.setFuente(fuenteDeCarga);

        // 4. Procesar y adjuntar los archivos subidos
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

            repositorioHechos.save(nuevoHecho);
            ctx.status(201).json(nuevoHecho);;
        }



    }



     */

}