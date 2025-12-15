package modelo.Agregador;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import kong.unirest.HttpResponse;
import kong.unirest.MultipartBody;
import kong.unirest.Unirest;
import modelo.Colecciones.Hecho;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

public class ClienteCargador {

    private static final String URL_CARGADOR_DINAMICO = System.getenv("URL_CARGADOR_DINAMICO");
    private static final String URL_CARGADOR = URL_CARGADOR_DINAMICO + "/hechos";

    private final ObjectMapper mapper;

    static {
        Unirest.config().socketTimeout(10000).connectTimeout(10000);
    }

    public ClienteCargador() {
        this.mapper = new ObjectMapper();
        this.mapper.registerModule(new JavaTimeModule());
        this.mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }


    public static class ArchivoMemoria {
        public String nombre;
        public byte[] contenido;

        public ArchivoMemoria(String nombre, byte[] contenido) {
            this.nombre = nombre;
            this.contenido = contenido;
        }
    }


    public Hecho publicarHecho(Map<String, Object> campos, List<ArchivoMemoria> archivos) throws Exception {

        Map<String, Object> camposParaUnirest = new java.util.HashMap<>(campos);

        MultipartBody request = Unirest.post(URL_CARGADOR)
                .fields(camposParaUnirest);

        for (ArchivoMemoria file : archivos) {

            request.field("archivos", file.contenido, file.nombre);
        }

        HttpResponse<String> response = request.asString();

        if (!response.isSuccess()) {
            throw new RuntimeException("Error en Cargador Dinamico (" + response.getStatus() + "): " + response.getBody());
        }

        return mapper.readValue(response.getBody(), Hecho.class);
    }
}