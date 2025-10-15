package presentacion.api.publica;

import io.javalin.Javalin;
import io.javalin.http.Context;
import modelo.Colecciones.Categoria;
import modelo.Colecciones.Hecho;
import modelo.Colecciones.Ubicacion;
import persistencia.JPAUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter; // Importar DateTimeFormatter
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.stream.Collectors;

public class CargaController {

    public static void addRoutes(Javalin app) {
        app.post("/carga-hechos-csv", CargaController::cargarHechosDesdeCSV);
    }

    public static void cargarHechosDesdeCSV(Context ctx) {
        int hechosGuardados = 0;
        // Definimos el formateador de fecha para dd/MM/yyyy
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try {
            InputStream inputStream = CargaController.class.getClassLoader().getResourceAsStream("static/desastres_naturales_argentina.csv");
            if (inputStream == null) {
                ctx.status(404).result("Archivo CSV no encontrado en el classpath.");
                return;
            }

            List<String> lineas = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))
                    .lines().collect(Collectors.toList());

            if (lineas.isEmpty()) {
                ctx.status(400).result("El archivo CSV está vacío.");
                return;
            }

            String cabecera = lineas.get(0);
            char delimitador = cabecera.contains(";") ? ';' : ',';
            System.out.println("DELIMITADOR DETECTADO: '" + delimitador + "'");
            String regex = delimitador + "(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)";

            for (int i = 1; i < lineas.size(); i++) {
                EntityManager em = JPAUtil.getEntityManager();
                EntityTransaction tx = em.getTransaction();

                try {
                    String[] datos = lineas.get(i).split(regex, -1);


                    if (datos.length < 6) {
                        System.err.println("ADVERTENCIA: Ignorando línea N°" + (i + 1) + " por tener " + datos.length + " columnas (se esperaban 6).");
                        continue;
                    }

                    String titulo = datos[0].replace("\"", "").trim();
                    String descripcion = datos[1].replace("\"", "").trim();
                    String nombreCategoria = datos[2].replace("\"", "").trim();
                    double latitud = Double.parseDouble(datos[3].replace("\"", "").trim());
                    double longitud = Double.parseDouble(datos[4].replace("\"", "").trim());
                    // Usamos el nuevo formateador para la fecha
                    LocalDate fechaHecho = LocalDate.parse(datos[5].replace("\"", "").trim(), dateFormatter);

                    // Valores por defecto para los campos faltantes
                    String pais = "DESCONOCIDO";
                    String ciudad = "DESCONOCIDO";
                    String localidad = "DESCONOCIDO";

                    tx.begin();

                    Categoria categoria = findOrCreateCategoria(em, nombreCategoria);
                    Ubicacion ubicacion = findOrCreateUbicacion(em, latitud, longitud, pais, ciudad, localidad);

                    Hecho nuevoHecho = new Hecho();
                    nuevoHecho.setTitulo(titulo);
                    nuevoHecho.setDescripcion(descripcion);
                    nuevoHecho.setFechaHecho(fechaHecho);
                    nuevoHecho.setCategoria(categoria);
                    nuevoHecho.setUbicacion(ubicacion);

                    em.persist(nuevoHecho);

                    tx.commit();
                    hechosGuardados++;

                } catch (DateTimeParseException | NumberFormatException e) {
                    if (tx.isActive()) tx.rollback();
                    System.err.println("ADVERTENCIA: Ignorando línea mal formateada N°" + (i + 1) + ". Causa: " + e.getMessage());
                } catch (Exception e) {
                    if (tx.isActive()) tx.rollback();
                    System.err.println("ERROR: No se pudo procesar la línea N°" + (i + 1) + ". Causa: " + e.getMessage());
                } finally {
                    if (em.isOpen()) {
                        em.close();
                    }
                }
            }
            ctx.status(200).result("Carga de hechos desde CSV completada. Hechos guardados: " + hechosGuardados + " de " + (lineas.size() - 1) + " líneas procesadas.");
        } catch (Exception e) {
            ctx.status(500).result("Error GRAVE al procesar el archivo CSV: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static Categoria findOrCreateCategoria(EntityManager em, String nombre) {
        TypedQuery<Categoria> query = em.createQuery("SELECT c FROM Categoria c WHERE c.nombre = :nombre", Categoria.class);
        query.setParameter("nombre", nombre.trim());
        try {
            return query.getSingleResult();
        } catch (NoResultException e) {
            Categoria nuevaCategoria = new Categoria();
            nuevaCategoria.setNombre(nombre.trim());
            em.persist(nuevaCategoria);
            return nuevaCategoria;
        }
    }

    private static Ubicacion findOrCreateUbicacion(EntityManager em, double latitud, double longitud, String pais, String ciudad, String localidad) {
        TypedQuery<Ubicacion> query = em.createQuery("SELECT u FROM Ubicacion u WHERE u.latitud = :latitud AND u.longitud = :longitud", Ubicacion.class);
        query.setParameter("latitud", latitud);
        query.setParameter("longitud", longitud);
        try {
            return query.getSingleResult();
        } catch (NoResultException e) {
            Ubicacion nuevaUbicacion = new Ubicacion(latitud, longitud, pais, ciudad, localidad);
            em.persist(nuevaUbicacion);
            return nuevaUbicacion;
        }
    }
}