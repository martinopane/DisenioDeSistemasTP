package presentacion.Api.administrativa;

import java.time.LocalDate;
import java.util.*;
import java.util.regex.Pattern;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import modelo.Colecciones.Coleccion;
import modelo.Colecciones.Cuenta;
import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Fuentes.TipoFuente;
import modelo.Colecciones.Ubicacion;
import modelo.Consenso.Consenso;
import modelo.Consenso.ConsensoFactory;
import modelo.Criterios.*;
import persistencia.RepositorioColecciones;
import persistencia.RepositorioFuentes;
import persistencia.RepositorioUbicaciones;

public class ColeccionController {

    // Regex enterga 2 cumplir requerimiento
    private static final Pattern HANDLE_PATTERN = Pattern.compile("^[a-zA-Z0-9]+$");
    public static void addRoutes(Javalin app) {

        app.post("/admin/colecciones", ColeccionController::crearColeccionHandler);
        app.put("/admin/colecciones/{handle}", ColeccionController::reemplazarColeccionHandler);
        app.patch("/admin/colecciones/{handle}", ColeccionController::modificarColeccionHandler);
        app.delete("/admin/colecciones/{handle}", ColeccionController::eliminarColeccionHandler);


    }


    private static void crearColeccionHandler(Context ctx) {

        Map<String, Object> body = ctx.bodyAsClass(Map.class);
        RepositorioColecciones repo = RepositorioColecciones.get();


        try {
            Consenso consenso = ConsensoFactory.crear((String) body.get("consenso"));
            List<CriterioDePertenencia> criterios = parsearCriterios((List<Map<String, Object>>) body.get("criterios"));
            Cuenta creador = null; // TODO: Implementar autenticación para obtener la cuenta admin

            List<Fuente> fuentes = parsearFuentes((List<Map<String, Object>>) body.get("fuentes"));


            Coleccion nuevaColeccion = new Coleccion();
            nuevaColeccion.setTitulo((String) body.get("titulo"));
            nuevaColeccion.setDescripcion((String) body.get("descripcion"));
            nuevaColeccion.setConsenso(consenso);
            nuevaColeccion.setCriteriosDePertenencia(criterios);
            nuevaColeccion.setCreador(creador);
            for(Fuente f : fuentes){
                nuevaColeccion.agregarFuente(f);
            }

            repo.salvarColeccion(nuevaColeccion);
            ctx.status(HttpStatus.CREATED).json(nuevaColeccion.toMap());

        } catch (Exception e) {
            ctx.status(HttpStatus.BAD_REQUEST).json("Error en el formato del JSON o al guardar: " + e.getMessage()); // Usar 400 Bad Request
            e.printStackTrace(); // Loguear el error para debug
        }
    }


    private static void reemplazarColeccionHandler(Context ctx) {
        String handle = ctx.pathParam("handle");
        RepositorioColecciones repo = RepositorioColecciones.get();
        Optional<Coleccion> coleccionOpt = repo.getColeccion(handle); // Buscar por handle

        if (coleccionOpt.isEmpty()) {
            ctx.status(HttpStatus.NOT_FOUND).json("Colección no encontrada con handle: " + handle); // Usar 404 Not Found
            return;
        }

        Map<String, Object> body = ctx.bodyAsClass(Map.class);
        Coleccion coleccion = coleccionOpt.get();

        try {

            coleccion.setTitulo((String) body.get("titulo"));
            coleccion.setDescripcion((String) body.get("descripcion"));
            coleccion.setHandler((String) body.get("handle")); // Ppodría necesitar validación extra
            coleccion.setConsenso(ConsensoFactory.crear((String) body.get("consenso")));
            coleccion.setCriteriosDePertenencia(parsearCriterios((List<Map<String, Object>>) body.get("criterios")));

            repo.actualizarColeccion(coleccion);
            ctx.status(HttpStatus.OK).json(coleccion.toMap());

        } catch (Exception e) {
            ctx.status(HttpStatus.BAD_REQUEST).json("Error en el formato del JSON o al actualizar: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static List<Fuente> parsearFuentes(List<Map<String, Object>> fuentesRaw) {
        if (fuentesRaw == null) return new ArrayList<>();

        List<Fuente> result = new ArrayList<>();
        RepositorioFuentes repoFuentes = RepositorioFuentes.get();

        for (Map<String, Object> f : fuentesRaw) {
            try {
                String tipoStr = (String) f.get("tipo");
                String url = (String) f.get("url");

                if (tipoStr == null || url == null) continue;

                TipoFuente tipo = TipoFuente.valueOf(tipoStr.toUpperCase());

                // Verificar si ya existe una fuente con ese tipo + url
                Fuente existente = repoFuentes.buscarFuenteExistente(tipo, url);
                if (existente != null) {
                    result.add(existente);
                    continue;
                }

                // Crear nueva
                Fuente nueva = new Fuente();
                nueva.setTipoFuente(tipo);
                nueva.setUrl(url);
                nueva.setReprocesar(false);

                // Persistirla
                repoFuentes.save(nueva);

                result.add(nueva);

            } catch (Exception e) {
                System.err.println("No se pudo parsear fuente: " + f);
                e.printStackTrace();
            }
        }

        return result;
    }


    private static void modificarColeccionHandler(Context ctx) {
        String handle = ctx.pathParam("handle");
        RepositorioColecciones repo = RepositorioColecciones.get();
        Optional<Coleccion> coleccionOpt = repo.getColeccion(handle);

        if (coleccionOpt.isEmpty()) {
            ctx.status(HttpStatus.NOT_FOUND).json("Colección no encontrada con handle: " + handle);
            return;
        }

        Map<String, Object> body = ctx.bodyAsClass(Map.class);
        Coleccion coleccion = coleccionOpt.get();

        try {
            boolean modificado = false; // Flag para saber si hubo cambios

            // Actualización parcial (PATCH modifica solo lo que viene)
            if (body.containsKey("titulo")) {
                coleccion.setTitulo((String) body.get("titulo"));
                modificado = true;
            }
            if (body.containsKey("descripcion")) {
                coleccion.setDescripcion((String) body.get("descripcion"));
                modificado = true;
            }
            if (body.containsKey("handle")) {
                coleccion.setHandler((String) body.get("handle"));
                modificado = true;
            }
            if (body.containsKey("consenso")) {
                coleccion.setConsenso(ConsensoFactory.crear((String) body.get("consenso")));
                modificado = true;
            }
            // "Agregar o quitar fuentes" se implementa cambiando los criterios
            if (body.containsKey("criterios") /* || body.containsKey("otros_criterios") */) {
                List<Map<String, Object>> criterios = (List<Map<String, Object>>) body.get("criterios");
                coleccion.setCriteriosDePertenencia(parsearCriterios(criterios));
                modificado = true;
            }

            // Solo actualizamos si hubo cambios
            if (modificado) {
                repo.actualizarColeccion(coleccion);
            }

            ctx.status(HttpStatus.OK).json(coleccion.toMap());

        } catch (Exception e) {
            ctx.status(HttpStatus.BAD_REQUEST).json("Error en el formato del JSON o al modificar: " + e.getMessage());
            e.printStackTrace();
        }
    }
    private static void eliminarColeccionHandler(Context ctx) {
        String handle = ctx.pathParam("handle");
        RepositorioColecciones repo = RepositorioColecciones.get();
        Optional<Coleccion> coleccionOpt = repo.getColeccion(handle);

        if (coleccionOpt.isEmpty()) {
            ctx.status(404).json("Colección no encontrada con handle: " + handle);
            return;
        }

        try {
            repo.delete(coleccionOpt.get());
            ctx.status(204); // "No Content" - Éxito, sin nada que devolver
        } catch (Exception e) {
            ctx.status(500).json("Error al eliminar la colección: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static List<CriterioDePertenencia> parsearCriterios(List<Map<String, Object>> criteriosRaw) {
        List<CriterioDePertenencia> criterios = new ArrayList<>();
        if (criteriosRaw == null) return criterios;

        System.out.println("Largo: " + criteriosRaw.size());

        for (Map<String, Object> c : criteriosRaw) {
            String tipo = (String) c.get("tipo");
            System.out.println("TIPO: " + tipo);
            if (tipo == null) continue;
            switch (tipo.toLowerCase()) {
                case "categoria":
                    String nombreCat = (String) c.get("categoria");
                    if (nombreCat != null) {
                        criterios.add(new CriterioCategoria(nombreCat));
                    }
                    break;
                case "fechahecho":
                    String fd = (String) c.get("fechaDesde");
                    String fh = (String) c.get("fechaHasta");

                    LocalDate desde = fd != null ? LocalDate.parse(fd) : null;
                    LocalDate hasta = fh != null ? LocalDate.parse(fh) : null;

                    criterios.add(new CriterioFechaHecho(desde, hasta));
                    break;

                case "fechacarga":
                    fd = (String) c.get("fechaDesde");
                    fh = (String) c.get("fechaHasta");

                    desde = fd != null ? LocalDate.parse(fd) : null;
                    hasta = fh != null ? LocalDate.parse(fh) : null;

                    criterios.add(new CriterioFechaCarga(desde, hasta));
                    break;
                case "origen":
                    String origen = (String) c.get("origen");
                    criterios.add(new CriterioOrigen(origen));
                    break;
                case "ubicacion":
                    String pais = (String) c.get("pais");
                    String provincia = (String) c.get("provincia");
                    String localidad = (String) c.get("localidad");

                    // Validación mínima
                    if (pais == null) {
                        System.out.println("Criterio ubicación ignorado: sin país");
                        break;
                    }
                    Ubicacion ubicacion = new Ubicacion(0.0,0.0, pais, provincia, localidad);
                    CriterioUbicacion cu = new CriterioUbicacion();
                    cu.setUbicacion(ubicacion);
                    criterios.add(cu);
                    break;

                default:
                    System.out.println("Criterio no reconocido: " + tipo);
            }
        }


        // TODO: Añadir más criterios si se necesitan (fecha, ubicación, etc.)
        // if (body.containsKey("criterio_fecha_desde")) { ... }

        return criterios;
    }


}