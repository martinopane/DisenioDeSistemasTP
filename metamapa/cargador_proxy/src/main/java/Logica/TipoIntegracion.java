package Logica;

import Modelo.Hecho;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.core.Response;
import org.apache.cxf.jaxrs.client.WebClient;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public interface TipoIntegracion {
    public ArrayList<Hecho> importarHechos(String link) throws JsonProcessingException;
}
