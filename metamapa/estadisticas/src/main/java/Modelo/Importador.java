package Modelo;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.core.Response;
import org.apache.cxf.Bus;
import org.apache.cxf.BusFactory;
import org.apache.cxf.jaxrs.client.WebClient;
import org.apache.cxf.phase.PhaseManager;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Importador {
    public List<Hecho> importarHechos() throws JsonProcessingException {
        List<Hecho> hechos = new ArrayList<Hecho>();

        WebClient clientHechos = WebClient.create("http://agregador-dev:8080/hechos");

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        Response response = clientHechos.header("Content-Type", "application/json").get();

        int status = response.getStatus();
        String body = response.readEntity(String.class);
        System.out.println("Status: " + status);
        System.out.println("Body: " + body);

        if(status == 200){
            Hecho[] hechosResponse = objectMapper.readValue(body, Hecho[].class);
            hechos = Arrays.asList(hechosResponse);
        }

        return hechos;
    }

    public Coleccion importarColeccion(String id){
        return null;
    }
}
