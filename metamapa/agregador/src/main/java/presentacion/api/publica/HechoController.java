package presentacion.api.publica;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.UploadedFile;

import modelo.Colecciones.ContenidoMultimedia;
import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Hecho;
import modelo.SolicitudEliminacion.SolicitudEliminacion;
import persistencia.RepositorioFuentes;
import persistencia.RepositorioHechos;
import modelo.Colecciones.Fuentes.TipoFuente;
import persistencia.RepositorioSolicitudes;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class HechoController {


    // Instanciamos los repositorios que vamos a necesitar
    private static final RepositorioHechos repositorioHechos = RepositorioHechos.getInstancia();
    //private static final RepositorioSolicitudes repositorioSolicitudes = RepositorioSolicitudes.g();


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

                /*
                multimedia.setTipoMime(archivo.contentType());
                multimedia.setDatos(archivo.content().readAllBytes());
                */


                nuevoHecho.agregarMultimedia(multimedia);
            } catch (Exception e) {
                ctx.status(500).result("Error al leer el archivo: " + archivo.filename());
                return;
            }

            RepositorioHechos repositorioHechos = RepositorioHechos.getInstancia();
            repositorioHechos.save(nuevoHecho);
            ctx.status(201).json(nuevoHecho);
        }



    }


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

        // Agregado: Consultar solicitudes de eliminación de un hecho.
        app.get("/hechos/{idHecho}/solicitudes", HechoController::consultarSolicitudesEliminacionHandler);
        app.get("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::consultarSolicitudEliminacionHandler);
        // Generar una solicitud de eliminación a un hecho
        app.post("/hechos/{idHecho}/solicitudes", HechoController::crearSolicitudEliminacionHandler);
        // Aprobar o denegar una solicitud de eliminación de un hecho.
        app.patch("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::modificarSolicitudEliminacionHandler);
        // Ejemplo de uso: Aprobar o denegar una solicitud de eliminación de un hecho.
        // app.patch("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::modificarSolicitudEliminacionHandler); BODY: { "estado": "aprobada" }
        // app.patch("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::modificarSolicitudEliminacionHandler); BODY: { "estado": "denegada" }

        // Reportar un hecho
        // ...
        app.post("/hechos", HechoController::crearHechoConMultimedia);
        app.post("/hechos/{idHecho}/reportes", HechoController::reportarHechoHandler);



    }

    private static void consultarHechosHandler(Context ctx) {
        // TODO: Aquí se podría agregar lógica de filtrado basada en query params
        // Por ejemplo: ctx.queryParam("categoria"), ctx.queryParam("fecha_desde"), etc.

    List <Hecho> hechos = RepositorioHechos.getInstancia().findAll();
        ctx.json(hechos);

    }

    private static void consultarHechoHandler(Context ctx) {

        Long idHecho=Long.parseLong(ctx.pathParam("idHecho"));
        Hecho hecho = RepositorioHechos.getInstancia().findAll().get(idHecho.intValue());

        if (hecho != null) {
            ctx.json(hecho);
        } else {
            ctx.status(404).result("Hecho no encontrado para el ID: " + idHecho);
        }


    }

    private static void consultarSolicitudesEliminacionHandler(Context ctx) {

        Long idHecho=Long.parseLong(ctx.pathParam("idHecho"));
        Hecho hecho = RepositorioHechos.getInstancia().findAll().get(idHecho.intValue());

        if (hecho != null) {
            //List<SolicitudEliminacion> solicitudes = repositorioSolicitudes.findByHecho(hecho);
           // ctx.json(solicitudes);
        }

    }

    private static void consultarSolicitudEliminacionHandler(Context ctx) {
        String hechoId = ctx.pathParam("idHecho");
        String solicitudId = ctx.pathParam("idSolicitudEliminacion");
        // TODO: Lógica para obtener una solicitud de eliminación específica
    }

    private static void crearSolicitudEliminacionHandler(Context ctx) {
        String hechoId = ctx.pathParam("idHecho");
        // TODO: Lógica para crear colección
        ctx.status(201).result("Solicitud de eliminación creada");
    }

    private static void modificarSolicitudEliminacionHandler(Context ctx) {
        String hechoId = ctx.pathParam("idHecho");
        String solicitudId = ctx.pathParam("idSolicitudEliminacion");
        // TODO: Lógica para modificar solicitud de eliminación
    }

    private static void reportarHechoHandler(Context ctx) {
        String hechoId = ctx.pathParam("idHecho");
        // TODO: Lógica para reportar un hecho
    }



}