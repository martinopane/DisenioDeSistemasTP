package modelo.Agregador;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.javalin.http.UploadedFile;
import kong.unirest.HttpResponse;
import kong.unirest.MultipartBody;
import kong.unirest.Unirest;
import modelo.Colecciones.Hecho;

import java.util.List;
import java.util.Map;

public class ClienteCargador {

    private static final String URL_CARGADOR = "http://cargador_dinamico_1:8083/hechos";

    private final ObjectMapper mapper;


    static {
        Unirest.config().socketTimeout(10000).connectTimeout(10000);
    }

    public ClienteCargador() {
        this.mapper = new ObjectMapper();
        this.mapper.registerModule(new JavaTimeModule());


    }

    public Hecho publicarHecho(Map<String, Object> campos, List<UploadedFile> archivos) throws Exception {

        Map<String, Object> camposParaUnirest = new java.util.HashMap<>(campos);

        MultipartBody request = Unirest.post(URL_CARGADOR)
                .fields(camposParaUnirest);

        for (UploadedFile file : archivos) {
            request.field("archivos", file.content(), file.filename());
        }

        HttpResponse<String> response = request.asString();

        if (!response.isSuccess()) {
            throw new RuntimeException("Error en Cargador Dinamico (" + response.getStatus() + "): " + response.getBody());
        }

        return mapper.readValue(response.getBody(), Hecho.class);
    }
}