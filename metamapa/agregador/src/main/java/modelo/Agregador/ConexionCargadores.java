package modelo.Agregador;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import modelo.Colecciones.Categoria;
import modelo.Colecciones.Hecho;
import modelo.Colecciones.Ubicacion;
import persistencia.JPAUtil;

// Imports específicos de Apache HttpClient 5
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.net.URIBuilder; // Usaremos URIBuilder para más flexibilidad

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ConexionCargadores {


    private static final ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());


    private static class HechoDTO {
        public String titulo, descripcion, categoria, pais, ciudad, localidad;
        public double latitud, longitud;
        public LocalDate fechaHecho;
    }

    public ArrayList<Hecho> obtenerHechosEstatica() {
        ArrayList<Hecho> hechosConvertidos = new ArrayList<>();

        String urlTarget = "http://cargador_estatico:8084/hechos";


        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {


            HttpGet httpGet = new HttpGet(urlTarget);
            System.out.println("Intentando conectar a: " + urlTarget);


            hechosConvertidos = httpClient.execute(httpGet, response -> {
                int statusCode = response.getCode();
                HttpEntity entity = response.getEntity();
                ArrayList<Hecho> resultado = new ArrayList<>();

                if (statusCode >= 200 && statusCode < 300 && entity != null) {
                    // Leemos el cuerpo de la respuesta como String
                    String jsonResponse = EntityUtils.toString(entity);
                    // Convertimos el JSON a DTOs
                    List<HechoDTO> dtos = objectMapper.readValue(jsonResponse, new TypeReference<List<HechoDTO>>() {});
                    System.out.println("Hechos (DTOs) recibidos del cargador estático: " + dtos.size());
                    // Convertimos DTOs a Hechos
                    for (HechoDTO dto : dtos) {
                        resultado.add(convertirDTOAHecho(dto));
                    }
                } else {
                    System.err.println("Error al contactar al cargador estático. Código: " + statusCode);
                    // Consumimos la entidad para liberar la conexión aunque haya error
                    EntityUtils.consumeQuietly(entity);
                }
                return resultado; // Devolvemos la lista (vacía si hubo error)
            });

        } catch (IOException e) {
            // Error de red o al procesar la respuesta
            System.err.println("Fallo grave de I/O en la conexión con el cargador estático ("+ urlTarget +"): " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            // Otro tipo de error (ej. JSON mal formado)
            System.err.println("Fallo grave en el procesamiento con el cargador estático ("+ urlTarget +"): " + e.getMessage());
            e.printStackTrace();
        }
        return hechosConvertidos;
    }


    private Hecho convertirDTOAHecho(HechoDTO dto) {
        Hecho hecho = new Hecho();
        hecho.setTitulo(dto.titulo);
        hecho.setDescripcion(dto.descripcion);
        hecho.setFechaHecho(dto.fechaHecho);

        EntityManager em = JPAUtil.getEntityManager();
        try {
            Categoria categoria = findOrCreateByNombre(em, Categoria.class, dto.categoria);
            Ubicacion ubicacion = findOrCreateUbicacion(em, dto.latitud, dto.longitud, dto.pais, dto.ciudad, dto.localidad);
            hecho.setCategoria(categoria);
            hecho.setUbicacion(ubicacion);
        } finally {
            em.close();
        }
        return hecho;
    }

    private Categoria findOrCreateByNombre(EntityManager em, Class<Categoria> clazz, String nombre) {
        TypedQuery<Categoria> query = em.createQuery("SELECT c FROM Categoria c WHERE c.nombre = :nombre", clazz);
        query.setParameter("nombre", nombre);
        try {
            return query.getSingleResult();
        } catch (NoResultException e) {
            EntityTransaction tx = null;
            try {
                tx = em.getTransaction();
                if (!tx.isActive()) { // Solo inicia si no está activa
                    tx.begin();
                }
                Categoria nuevaCategoria = new Categoria();
                nuevaCategoria.setNombre(nombre);
                em.persist(nuevaCategoria);
                if (tx.getRollbackOnly()) { // Si algo marcó para rollback, hazlo
                    tx.rollback();
                    throw new RuntimeException("Rollback forzado en findOrCreateCategoria");
                } else {
                    tx.commit();
                }
                return nuevaCategoria;
            } catch (Exception ex) {
                if (tx != null && tx.isActive()) tx.rollback();
                System.err.println("Error creando Categoria: " + ex.getMessage());
                throw ex;
            }
        }
    }

    private Ubicacion findOrCreateUbicacion(EntityManager em, double latitud, double longitud, String pais, String ciudad, String localidad) {
        TypedQuery<Ubicacion> query = em.createQuery("SELECT u FROM Ubicacion u WHERE u.latitud = :latitud AND u.longitud = :longitud", Ubicacion.class);
        query.setParameter("latitud", latitud);
        query.setParameter("longitud", longitud);
        try {
            return query.getSingleResult();
        } catch (NoResultException e) {
            EntityTransaction tx = null;
            try{
                tx = em.getTransaction();
                if (!tx.isActive()) {
                    tx.begin();
                }
                Ubicacion nuevaUbicacion = new Ubicacion(latitud, longitud, pais, ciudad, localidad);
                em.persist(nuevaUbicacion);
                if (tx.getRollbackOnly()) {
                    tx.rollback();
                    throw new RuntimeException("Rollback forzado en findOrCreateUbicacion");
                } else {
                    tx.commit();
                }
                return nuevaUbicacion;
            } catch (Exception ex) {
                if (tx != null && tx.isActive()) tx.rollback();
                System.err.println("Error creando Ubicacion: " + ex.getMessage());
                throw ex;
            }
        }
    }
}