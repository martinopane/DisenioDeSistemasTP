package Logica;

import Modelo.Hecho;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.core.Response;
import org.apache.cxf.Bus;
import org.apache.cxf.BusFactory;
import org.apache.cxf.jaxrs.client.WebClient;
import org.apache.cxf.phase.PhaseManager;
import org.apache.cxf.transport.ConduitInitiatorManager;
import org.apache.cxf.transport.http.DestinationRegistry;
import org.apache.cxf.transport.http.HTTPConduitFactory;
import org.apache.cxf.transport.http.HTTPTransportFactory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FuenteMetaMapa implements TipoIntegracion {

    private void setupBus() {
        // Asegura programáticamente que el transporte HTTP esté disponible
        Bus bus = BusFactory.getDefaultBus();

        // Se obtiene el DestinationRegistry desde el bus
        DestinationRegistry registry = bus.getExtension(DestinationRegistry.class);

        // Se instancia la implementación concreta HTTPTransportFactory pasándole el DestinationRegistry
        HTTPTransportFactory httpTransportFactory = new HTTPTransportFactory(registry);

        ConduitInitiatorManager cim = bus.getExtension(ConduitInitiatorManager.class);

        // Se registra la factory para los namespaces de http y https
        cim.registerConduitInitiator("http://cxf.apache.org/transports/http", httpTransportFactory);
        cim.registerConduitInitiator("https://cxf.apache.org/transports/http", httpTransportFactory);
    }

    public ArrayList<Hecho> importarHechos(String link) throws JsonProcessingException {
        setupBus();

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

        return (ArrayList<Hecho>) hechos;
    }


}
