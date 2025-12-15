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
import modelo.Colecciones.ExternalUbicacion;
import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Fuentes.TipoFuente;
import modelo.Colecciones.Ubicacion;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.config.RequestConfig; // IMPORTANTE
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.util.Timeout; // IMPORTANTE
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import persistencia.RepositorioFuentes;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class ConexionCargadores {
    private final String urlEstatica;
    private final String urlDinamica;
    private final String urlProxy;
    private final ObjectMapper objectMapper;
    private final CloseableHttpClient httpClient;

    public ConexionCargadores() {

        String envEstatica = System.getenv("URL_CARGADOR_ESTATICO");
        String envDinamica = System.getenv("URL_CARGADOR_DINAMICO");
        String envProxy = System.getenv("URL_CARGADOR_PROXY");
        String baseEstatica = (envEstatica != null && !envEstatica.isEmpty())
                ? envEstatica
                : "http://cargador_estatico_1:8084/";


        if (!baseEstatica.endsWith("/")) {
            baseEstatica += "/";
        }
        this.urlEstatica = baseEstatica;

        String baseDinamica = (envDinamica != null && !envDinamica.isEmpty())
                ? envDinamica
                : "http://cargador_dinamico_1:8083/api/hechos";


        if (!baseDinamica.endsWith("/api/hechos")) {
            if (baseDinamica.endsWith("/")) {
                baseDinamica = baseDinamica.substring(0, baseDinamica.length() - 1);
            }
            baseDinamica += "/api/hechos";
        }
        this.urlDinamica = baseDinamica;

        String baseProxy = (envProxy != null && !envProxy.isEmpty())
                ? envProxy
                : "http://cargador_proxy_1:8085/";

        if (!baseProxy.endsWith("/")) {
            baseProxy += "/";
        }
        this.urlProxy = baseProxy;

        System.out.println("🔌 [Config] URL Estática Normalizada: " + this.urlEstatica);
        System.out.println("🔌 [Config] URL Dinámica Normalizada: " + this.urlDinamica);
        System.out.println("🔌 [Config] URL Proxy Normalizada: " + this.urlProxy);

        this.objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        this.httpClient = HttpClients.createDefault();
    }


    public ArrayList<HechoDTO> obtenerHechosEstatica() {
        ArrayList<HechoDTO> hechoDTOs = new ArrayList<>();
        List<Fuente> fuentesEstaticasExistentes = RepositorioFuentes.get().findByTipoFuente(TipoFuente.ESTATICA);
        List<String> fuentesEstaticasAgregador = fuentesEstaticasExistentes.stream().map(Fuente::getUrl).toList();
        List<String> fuentesEstaticas = List.of();

        // Ahora es seguro concatenar porque urlEstatica tiene "/" al final
        HttpGet request1 = new HttpGet(urlEstatica + "datasets");

        try (CloseableHttpResponse response = httpClient.execute(request1)) {
            int statusCode = response.getCode();
            System.out.println("Respuesta del cargador estático (datasets): " + statusCode);
            if (statusCode >= 200 && statusCode < 300) {
                HttpEntity entity = response.getEntity();
                String jsonResponse = EntityUtils.toString(entity);
                fuentesEstaticas = objectMapper.readValue(jsonResponse, new TypeReference<List<String>>() {});
            } else {
                System.err.println("Error listando datasets. Código: " + statusCode);
            }
        } catch (Exception e) {
            System.err.println("❌ Fallo I/O estático (" + urlEstatica + "): " + e.getMessage());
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
                System.out.println("Descargando dataset " + f + ": " + statusCode);
                if (statusCode >= 200 && statusCode < 300) {
                    HttpEntity entity = response.getEntity();
                    String jsonResponse = EntityUtils.toString(entity);
                    List<HechoDTO> hechosRaw = objectMapper.readValue(jsonResponse, new TypeReference<ArrayList<HechoDTO>>() {});
                    hechosRaw.forEach(h -> h.setUrlFuente(f));
                    hechoDTOs.addAll(hechosRaw);
                } else {
                    System.err.println("Error descargando dataset. Código: " + statusCode);
                }
            } catch (Exception e) {
                System.err.println("❌ Fallo I/O dataset " + f + ": " + e.getMessage());
            }
        }

        return hechoDTOs;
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
                System.err.println("Error dinámico. Código: " + statusCode);
            }
        } catch (Exception e) {
            System.err.println("❌ Fallo I/O dinámico (" + urlDinamica + "): " + e.getMessage());
        }
        return new ArrayList<>();
    }

    public List<HechoDTO> obtenerHechosProxy() {
        String endpoint = urlProxy + "hechos";
        System.out.println("Conectando a cargador proxy: " + endpoint);

        HttpGet request = new HttpGet(endpoint);
        try (CloseableHttpResponse response = httpClient.execute(request)) {
            int statusCode = response.getCode();
            System.out.println("Respuesta del cargador proxy: " + statusCode);
            if (statusCode >= 200 && statusCode < 300) {
                HttpEntity entity = response.getEntity();
                String jsonResponse = EntityUtils.toString(entity);
                List<HechoDTO> hechos = objectMapper.readValue(jsonResponse, new TypeReference<List<HechoDTO>>() {});

                hechos.forEach(h -> h.setTipoFuenteInterno(TipoFuente.PROXY));

                return hechos;
            } else {
                System.err.println("Error proxy. Código: " + statusCode);
            }
        } catch (Exception e) {
            System.err.println("❌ Fallo I/O proxy (" + endpoint + "): " + e.getMessage());
        }
        return new ArrayList<>();
    }

    public List<ContenidoMultimediaDTO> contenidosMultimedia;

    public List<ContenidoMultimediaDTO> getContenidosMultimedia() {
        return contenidosMultimedia;
    }

    public void setContenidosMultimedia(List<ContenidoMultimediaDTO> contenidosMultimedia) {
        this.contenidosMultimedia = contenidosMultimedia;
    }




    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class HechoDTO {
        public String titulo;
        public String descripcion;
        public String origen;
        public LocalDate fechaHecho;
        public TipoFuente tipoFuenteInterno;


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

        public void setTipoFuenteInterno(TipoFuente tipo) {
            this.tipoFuenteInterno = tipo;
        }

        public TipoFuente getTipoFuenteInterno() {
            return this.tipoFuenteInterno;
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
                return this.ubicacionObj.getLongitud();
            }
            return this.longitud;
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
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public String getTipoMime() { return tipoMime; }
        public void setTipoMime(String tipoMime) { this.tipoMime = tipoMime; }
        public String getUrl() { return url; }
        public void setUrl(String url) { this.url = url; }
    }


}