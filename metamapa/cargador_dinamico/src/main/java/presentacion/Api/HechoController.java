package presentacion.Api;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import io.javalin.http.UploadedFile;
import jakarta.persistence.EntityManager;

import logica.*; // Importamos todo logica
import logica.Fuentes.Fuente;
import logica.Fuentes.TipoFuente;
import logica.SolicitudEliminacion.SolicitudEliminacion;

import persistencia.*; // Importamos todo persistencia

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class HechoController {

    private static final RepositorioHechos repositorioHechos = RepositorioHechos.getInstancia();
    private static final RepositorioSolicitudes repositorioSolicitudes = RepositorioSolicitudes.getSolicitudInstancia();
    // REVISAR:::: SACAMOS RepositorioFuentes de aquí

    // Este método ya no es necesario aquí, se moverá la lógica al repositorio ????
    /*
    private static Fuente obtenerFuenteDeContribuciones() {
        // ...
    }
    */

    public static void addRoutes(Javalin app) {
        app.post("/hechos", HechoController::crearHechoConMultimedia);
  //todo:revisar si faltan rutasss
        app.get("/hechos/{idHecho}/solicitudes", HechoController::consultarSolicitudesEliminacionHandler);
        app.get("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::consultarSolicitudEliminacionHandler);
        app.post("/hechos/{idHecho}/solicitudes", HechoController::crearSolicitudEliminacionHandler);
        app.patch("/hechos/{idHecho}/solicitudes/{idSolicitudEliminacion}", HechoController::modificarSolicitudEliminacionHandler);
    }


    // --- Métodos de Solicitudes (sin cambios) ---
    private static void consultarSolicitudesEliminacionHandler(Context ctx) { /*...*/ }
    private static void consultarSolicitudEliminacionHandler(Context ctx) { /*...*/ }
    private static void crearSolicitudEliminacionHandler(Context ctx) { /*...*/ }
    private static void modificarSolicitudEliminacionHandler(Context ctx) { /*...*/ }


    // --- MÉTODO MODIFICADO ---
    public static void crearHechoConMultimedia(Context ctx) {

        // 1. Obtener parámetros del formulario
        String titulo = ctx.formParam("titulo");
        String descripcion = ctx.formParam("descripcion");
        String fechaHechoStr = ctx.formParam("fechaHecho");
        String latitudStr = ctx.formParam("latitud");
        String longitudStr = ctx.formParam("longitud");
        String categoriaNombre = ctx.formParam("categoriaNombre");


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

            Categoria categoria = new Categoria();
            categoria.setNombre(categoriaNombre);

            // NO obtenemos la fuente aquí

            // 3. Crear el Hecho (sin fuente asignada aún)
            Hecho nuevoHecho = new Hecho();
            nuevoHecho.setTitulo(titulo);
            nuevoHecho.setDescripcion(descripcion);
            nuevoHecho.setFechaHecho(LocalDate.parse(fechaHechoStr));
            nuevoHecho.setFechaCarga(LocalDate.now());
            nuevoHecho.setUbicacion(ubicacion);
            nuevoHecho.setCategoria(categoria);
            nuevoHecho.setOrigen(Origen.CONTRIBUYENTE);
            // fuenteDeCarga se asignará en el repositorio
            nuevoHecho.setVisible(true);
            nuevoHecho.setAnonimo(false);

            // 4. Procesar archivos (la relación Hecho <-> ContenidoMultimedia tiene Cascade.ALL)
            List<UploadedFile> archivos = ctx.uploadedFiles("archivos");
            for (UploadedFile archivo : archivos) {
                ContenidoMultimedia multimedia = new ContenidoMultimedia(
                        archivo.filename(),
                        archivo.contentType(),
                        archivo.content().readAllBytes(),
                        nuevoHecho // Importante asignar el hecho aquí
                );
                nuevoHecho.agregarMultimedia(multimedia); // El Hecho maneja la relación bidireccional
            }

            // 5. Guardar y responder (Pasamos el TipoFuente al repositorio)
            // ¡CAMBIO CLAVE!
            repositorioHechos.saveConFuente(nuevoHecho, TipoFuente.DINAMICA);

            ctx.status(201).json(nuevoHecho);

        } catch (NumberFormatException e) {
            ctx.status(400).result("Latitud y Longitud deben ser números válidos.");
        } catch (Exception e) {
            ctx.status(500).result("Error interno al procesar el hecho: " + e.getMessage());
            e.printStackTrace(); // Imprime el stack trace en los logs del contenedor
        }
    }
}