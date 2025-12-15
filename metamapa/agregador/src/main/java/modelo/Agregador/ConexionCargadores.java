package modelo.Agregador;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import modelo.Colecciones.ExternalUbicacion; // Asegúrate que este import sea correcto
import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Fuentes.TipoFuente;
import modelo.Colecciones.Ubicacion;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.util.Timeout;
import persistencia.RepositorioFuentes;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class ConexionCargadores {
    private final String urlEstatica;
    private final String urlDinamica;
    private final ObjectMapper objectMapper;
    private final CloseableHttpClient httpClient;

    public ConexionCargadores() {
        this.urlEstatica = System.getenv("URL_CARGADOR_ESTATICO") != null ? System.getenv("URL_CARGADOR_ESTATICO") : "http://cargador_estatico_1:8084/";
        this.urlDinamica = System.getenv("URL_CARGADOR_DINAMICO") != null ? System.getenv("URL_CARGADOR_DINAMICO") : "http://cargador_dinamico_1:8083/api/hechos";
 
        this.objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        RequestConfig config = RequestConfig.custom()
                .setConnectTimeout(Timeout.ofMilliseconds(5000))
                .setResponseTimeout(Timeout.ofMilliseconds(5000))
                .build();


        this.httpClient = HttpClients.custom()
                .setDefaultRequestConfig(config)
                .build();
    }


    public ArrayList<HechoDTO> obtenerHechosEstatica() {
        ArrayList<HechoDTO> hechoDTOs = new ArrayList<>();
        List<Fuente> fuentesEstaticasExistentes = RepositorioFuentes.get().findByTipoFuente(TipoFuente.ESTATICA);
        List<String> fuentesEstaticasAgregador = fuentesEstaticasExistentes.stream().map(Fuente::getUrl).toList();
        List<String> fuentesEstaticas = List.of();
        HttpGet request1 = new HttpGet(urlEstatica + "datasets");
        try (CloseableHttpResponse response = httpClient.execute(request1)) {
            int statusCode = response.getCode();
            System.out.println("Respuesta del cargador estático: " + statusCode);
            if (statusCode >= 200 && statusCode < 300) {
                HttpEntity entity = response.getEntity();
                String jsonResponse = EntityUtils.toString(entity);
                fuentesEstaticas = objectMapper.readValue(jsonResponse, new TypeReference<List<String>>() {});
            } else {
                System.err.println("Error al obtener hechos del cargador estático. Código: " + statusCode);
            }
        } catch (Exception e) {
            System.err.println("Fallo I/O en conexión con cargador estático (" + urlEstatica + "): " + e.getMessage());
        }

        Set<String> fuentesNuevas = new HashSet<>();
        fuentesNuevas.addAll(fuentesEstaticas.stream()
                .filter(f -> !fuentesEstaticasAgregador.contains(f))
                .toList());

        fuentesNuevas.addAll(fuentesEstaticasExistentes.stream()
                .filter(Fuente::getReprocesar).map(Fuente::getUrl).toList());

        for(String f : fuentesNuevas) {
            HttpGet request2 = new HttpGet(urlEstatica + "datasets/" + f);
            try (CloseableHttpResponse response = httpClient.execute(request2)) {
                int statusCode = response.getCode();
                System.out.println("Respuesta del cargador estático: " + statusCode);
                if (statusCode >= 200 && statusCode < 300) {
                    HttpEntity entity = response.getEntity();
                    String jsonResponse = EntityUtils.toString(entity);
                    List<HechoDTO> hechosRaw = objectMapper.readValue(jsonResponse, new TypeReference<ArrayList<HechoDTO>>() {});
                    hechosRaw.forEach(h -> h.setUrlFuente(f));
                    hechoDTOs.addAll(hechosRaw);
                } else {
                    System.err.println("Error al obtener hechos del cargador estático. Código: " + statusCode);
                }
            } catch (Exception e) {
                System.err.println("Fallo I/O en conexión con cargador estático (" + urlEstatica + "): " + e.getMessage());
            }
        }

        System.out.println("Conectando a cargador estático: " + urlEstatica);

        return hechoDTOs;
    }

    public List<ContenidoMultimediaDTO> contenidosMultimedia;

    public List<ContenidoMultimediaDTO> getContenidosMultimedia() {
        return contenidosMultimedia;
    }

    public void setContenidosMultimedia(List<ContenidoMultimediaDTO> contenidosMultimedia) {
        this.contenidosMultimedia = contenidosMultimedia;
    }


    public List<HechoDTO> obtenerHechosDinamica() {
        System.out.println("Conectando a cargador dinámico: " + urlDinamica);
        HttpGet request = new HttpGet(urlDinamica);
        try (CloseableHttpResponse response = httpClient.execute(request)) {
            int statusCode = response.getCode();
            System.out.println("Respuesta del cargador dinámico: " + statusCode);
            if (statusCode >= 200 && statusCode < 300) {
                HttpEntity entity = response.getEntity();
                String jsonResponse = EntityUtils.toString(entity);

                return objectMapper.readValue(jsonResponse, new TypeReference<List<HechoDTO>>() {});
            } else {
                System.err.println("Error al obtener hechos del cargador dinámico. Código: " + statusCode);
            }
        } catch (Exception e) {
            System.err.println("Fallo I/O en conexión con cargador dinámico (" + urlDinamica + "): " + e.getMessage());
        }
        return new ArrayList<>();
    }


    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class HechoDTO {
        public String titulo;
        public String descripcion;
        public String origen;
        public LocalDate fechaHecho;


        @JsonIgnore
        public String categoria;

        public Double latitud;
        public Double longitud;
        public List<ContenidoMultimediaDTO> contenidosMultimedia;

        @JsonIgnore
        public CategoriaDTO categoriaObj;
        @JsonIgnore
        public UbicacionDTO ubicacionObj;

        public String urlFuente;


        public List<ContenidoMultimediaDTO> getContenidosMultimedia() {
            return contenidosMultimedia;
        }

        public void setContenidosMultimedia(List<ContenidoMultimediaDTO> contenidosMultimedia) {
            this.contenidosMultimedia = contenidosMultimedia;
        }
        public String getTitulo() { return titulo; }
        public void setTitulo(String titulo) { this.titulo = titulo; }
        public String getDescripcion() { return descripcion; }
        public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
        public String getOrigen() { return origen; }
        public void setOrigen(String origen) { this.origen = origen; }
        public LocalDate getFechaHecho() { return fechaHecho; }
        public void setFechaHecho(LocalDate fechaHecho) { this.fechaHecho = fechaHecho; }

        public String getUrlFuente() {
            return urlFuente;
        }
        public void setUrlFuente(String urlFuente) {
            this.urlFuente = urlFuente;
        }

        public String getCategoriaNombre() {
            if (this.categoriaObj != null && this.categoriaObj.getNombre() != null) {
                return this.categoriaObj.getNombre();
            }
            return this.categoria;
        }
        public void setCategoria(String categoria) { this.categoria = categoria; }
        public void setCategoriaObj(CategoriaDTO categoriaObj) { this.categoriaObj = categoriaObj; }

        public Double getLatitud() {
            if (this.ubicacionObj != null && this.ubicacionObj.getLatitud() != null) {
                return this.ubicacionObj.getLatitud();
            }
            return this.latitud;
        }
        public Double getLongitud() {
            if (this.ubicacionObj != null && this.ubicacionObj.getLongitud() != null) {
                return this.ubicacionObj.getLongitud(); // Fuente dinámica
            }
            return this.longitud; // Fuente estática
        }

        @JsonProperty("latitud")
        public void setLatitud(Double latitud) {
            this.latitud = latitud;
        }

        @JsonProperty("longitud")
        public void setLongitud(Double longitud) {
            this.longitud = longitud;
        }

        @JsonProperty("ubicacion")
        public void setUbicacionObj(UbicacionDTO ubicacionObj) {
            this.ubicacionObj = ubicacionObj;
        }

        @JsonProperty("categoria")
        public void setCategoriaPolimorfica(JsonNode node) {
            if (node == null) return;

            if (node.isTextual()) {

                this.categoria = node.asText();
                this.categoriaObj = null;
            } else if (node.isObject()) {

                ObjectMapper tempMapper = new ObjectMapper();
                tempMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

                this.categoriaObj = tempMapper.convertValue(node, CategoriaDTO.class);
                this.categoria = null;
            }
        }
    }


    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CategoriaDTO {
        public String nombre;
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
    }


    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class UbicacionDTO {
        public Double latitud;
        public Double longitud;
        public Double getLatitud() { return latitud; }
        public void setLatitud(Double latitud) { this.latitud = latitud; }
        public Double getLongitud() { return longitud; }
        public void setLongitud(Double longitud) { this.longitud = longitud; }
    }


    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ContenidoMultimediaDTO {
        public String nombre;
        public String tipoMime;
        public String url;

        // Getters y Setters
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }

        public String getTipoMime() { return tipoMime; }
        public void setTipoMime(String tipoMime) { this.tipoMime = tipoMime; }

        public String getUrl() { return url; }
        public void setUrl(String url) { this.url = url; }
    }



}

