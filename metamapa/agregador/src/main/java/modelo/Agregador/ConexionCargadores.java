package modelo.Agregador;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import modelo.Colecciones.ExternalUbicacion;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.io.entity.EntityUtils;

import java.time.LocalDate;
import java.util.ArrayList;

public class ConexionCargadores {
    private final String urlEstatica;
    private final String urlDinamica;
    private final ObjectMapper objectMapper;
    private final CloseableHttpClient httpClient;

    // Ya no necesitamos el servicio de ubicación aquí
    // private final ExternalUbicacion servicioUbicacion;

    public ConexionCargadores() {
        this.urlEstatica = System.getenv("URL_CARGADOR_ESTATICO") != null ? System.getenv("URL_CARGADOR_ESTATICO") : "http://cargador_estatico_1:8084/hechos";
        this.urlDinamica = System.getenv("URL_CARGADOR_DINAMICO") != null ? System.getenv("URL_CARGADOR_DINAMICO") : "http://cargador_dinamico_1:8085/hechos";

        this.objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        this.httpClient = HttpClients.createDefault();
        // this.servicioUbicacion = ExternalUbicacion.getInstancia(); // Ya no va aquí
    }

    /**
     * Obtiene los Hechos como DTOs (datos crudos) desde el servicio estático.
     * La normalización se hará en TareasDeCarga.
     */
    public ArrayList<HechoDTO> obtenerHechosEstatica() {
        System.out.println("Intentando conectar a: " + urlEstatica);
        HttpGet request = new HttpGet(urlEstatica);

        try (CloseableHttpResponse response = httpClient.execute(request)) {
            HttpEntity entity = response.getEntity();
            if (entity != null) {
                String result = EntityUtils.toString(entity);
                TypeReference<ArrayList<HechoDTO>> typeRef = new TypeReference<>() {};
                return objectMapper.readValue(result, typeRef);
            }
        } catch (Exception e) {
            System.err.println("Fallo grave de I/O en la conexión con el cargador estático (" + urlEstatica + "): " + e.getMessage());
            e.printStackTrace();
        }
        return new ArrayList<>();
    }


    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class HechoDTO {
        public String titulo;
        public String descripcion;
        public String origen;
        public LocalDate fechaHecho;
        public String categoria;
        public Double latitud;
        public Double longitud;

        // Getters y Setters
        public String getTitulo() { return titulo; }
        public void setTitulo(String titulo) { this.titulo = titulo; }
        public String getDescripcion() { return descripcion; }
        public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
        public String getOrigen() { return origen; }
        public void setOrigen(String origen) { this.origen = origen; }
        public LocalDate getFechaHecho() { return fechaHecho; }
        public void setFechaHecho(LocalDate fechaHecho) { this.fechaHecho = fechaHecho; }
        public String getCategoria() { return categoria; }
        public void setCategoria(String categoria) { this.categoria = categoria; }
        public Double getLatitud() { return latitud; }
        public void setLatitud(Double latitud) { this.latitud = latitud; }
        public Double getLongitud() { return longitud; }
        public void setLongitud(Double longitud) { this.longitud = longitud; }
    }


}