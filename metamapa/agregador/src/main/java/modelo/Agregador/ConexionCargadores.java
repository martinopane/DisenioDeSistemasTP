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

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ConexionCargadores {

    //CONEXION CON ESTATICA CSV

    private static final HttpClient httpClient = HttpClient.newHttpClient();
    private static final ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());

    // Clase DTO anidada para deserializar la respuesta del otro servicio
    private static class HechoDTO {
        public String titulo;
        public String descripcion;
        public String categoria;
        public double latitud;
        public double longitud;
        public LocalDate fechaHecho;
        public String pais;
        public String ciudad;
        public String localidad;
    }

    // Este es el método que será llamado por el Agregador para obtener los hechos
    public ArrayList<Hecho> obtenerHechosEstatica() {
        ArrayList<Hecho> hechosConvertidos = new ArrayList<>();
        try {
            // 1. Preparamos el GET request al servicio cargador_estatico
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("http://cargador_estatico_1:8084/hechos"))
                    .GET()
                    .build();

            // 2. Ejecutamos la llamada y obtenemos el JSON
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                // 3. Convertimos el JSON en una lista de DTOs
                List<HechoDTO> dtos = objectMapper.readValue(response.body(), new TypeReference<List<HechoDTO>>() {});
                System.out.println("Hechos (DTOs) recibidos del cargador estático: " + dtos.size());

                // 4. Transformamos cada DTO en una entidad Hecho completa
                for (HechoDTO dto : dtos) {
                    hechosConvertidos.add(convertirDTOAHecho(dto));
                }
            } else {
                System.err.println("Error al contactar al cargador estático. Código: " + response.statusCode());
            }

        } catch (Exception e) {
            System.err.println("Fallo grave en la conexión con el cargador estático: " + e.getMessage());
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
            // Reutilizamos la lógica de buscar/crear para enriquecer el Hecho
            Categoria categoria = findOrCreateCategoria(em, dto.categoria);
            Ubicacion ubicacion = findOrCreateUbicacion(em, dto.latitud, dto.longitud, dto.pais, dto.ciudad, dto.localidad);
            hecho.setCategoria(categoria);
            hecho.setUbicacion(ubicacion);
        } finally {
            em.close();
        }
        return hecho;
    }

    // Métodos auxiliares para interactuar con la BD del agregador
    private Categoria findOrCreateCategoria(EntityManager em, String nombre) {
        TypedQuery<Categoria> query = em.createQuery("SELECT c FROM Categoria c WHERE c.nombre = :nombre", Categoria.class);
        query.setParameter("nombre", nombre);
        try {
            return query.getSingleResult();
        } catch (NoResultException e) {
            Categoria nuevaCategoria = new Categoria();
            nuevaCategoria.setNombre(nombre);
            em.persist(nuevaCategoria);
            return nuevaCategoria;
        }
    }

    private Ubicacion findOrCreateUbicacion(EntityManager em, double latitud, double longitud, String pais, String ciudad, String localidad) {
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