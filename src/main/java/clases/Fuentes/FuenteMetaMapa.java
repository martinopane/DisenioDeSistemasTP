package clases.Fuentes;

import clases.Colecciones.Hecho;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import org.apache.cxf.jaxrs.client.WebClient;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.ws.rs.core.Response;
import java.util.ArrayList;

public class FuenteMetaMapa extends FuenteProxy {
    
    public ArrayList<Hecho> importarHechos(String link) throws JsonProcessingException {
        WebClient webClient = WebClient.create(link);
        ArrayList<Hecho> hechos = new ArrayList<>();

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        Response response = webClient
                .header("Content-Type", "application/json")
                .get();

        int status = response.getStatus();
        String responseBody = response.readEntity(String.class);
        if(status == 200) {
            hechos = mapper.readValue(responseBody, ArrayList.class);
        }

        return hechos;
    }



}
