package Modelo;

import Modelo.dtos.ColeccionDTO;
import Modelo.dtos.HechoDTO;
import Modelo.dtos.Mapper;
import Modelo.dtos.SolicitudDTO;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.core.Response;
import org.apache.cxf.Bus;
import org.apache.cxf.BusFactory;
import org.apache.cxf.jaxrs.client.WebClient;
import org.apache.cxf.transport.ConduitInitiatorManager;
import org.apache.cxf.transport.http.DestinationRegistry;
import org.apache.cxf.transport.http.HTTPTransportFactory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Importador {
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

    public List<Hecho> realizarImportacion() throws JsonProcessingException{
        List<Hecho> hechos = importarHechos();
        List<Coleccion> colecciones = importarColecciones();
        List<Solicitud> solicitudes = importarSolicitudes();

        System.out.println("Hechos: " + hechos.size());
        System.out.println("Colecciones: " + colecciones.size());
        System.out.println("Solicitudes: " + solicitudes.size());

        for(Coleccion coleccion : colecciones){
            List<Hecho> hechosColeccion = importarHechosColeccion(coleccion.getHandle());
            hechos.forEach(hecho -> {
                if(hechosColeccion.stream().anyMatch(hecho1 -> hecho1.getId() == hecho.getId())){
                    hecho.getColecciones().add(coleccion);
                }
            });
        }

        for(Hecho h : hechos){
            for(Solicitud solicitud : solicitudes){
                if(solicitud.getIdHecho() == h.getId()){
                    h.getSolicitudes().add(solicitud);
                }
            }
        }

        return hechos;
    }

    public List<Hecho> importarHechos() throws JsonProcessingException {

        setupBus();

        List<Hecho> hechos = new ArrayList<>();

        String agregadorPublicApiUrl = System.getenv("STATISTICS_PUBLIC_API_URL");

        WebClient clientHechos = WebClient.create(agregadorPublicApiUrl + "/api/hechos/");
        clientHechos.getConfiguration().getHttpConduit().getClient().setReceiveTimeout(120000);


        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        try{
            Response response = clientHechos.header("Content-Type", "application/json").get();

            int status = response.getStatus();
            String body = response.readEntity(String.class);

            if(status == 200){
                HechoDTO[] hechosResponse = objectMapper.readValue(body, HechoDTO[].class);
                hechos = Arrays.stream(hechosResponse).map(Mapper::fromDTO).collect(Collectors.toList());
            }

            System.out.println("Importación de hechos terminada con exito.");

            return hechos;
        }
        catch (Exception e){
            e.printStackTrace();
            System.err.println("Error al conectar con el servicio de hechos: " + e.getMessage());
            return new ArrayList<>();
        }

    }

    public List<Coleccion> importarColecciones() throws JsonProcessingException {
        setupBus();

        List<Coleccion> colecciones = new ArrayList<>();

        String agregadorPublicApiUrl = System.getenv("STATISTICS_PUBLIC_API_URL");

        WebClient client = WebClient.create(agregadorPublicApiUrl + "/api/colecciones/");
        client.getConfiguration().getHttpConduit().getClient().setReceiveTimeout(120000);

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        try{
            Response response = client.header("Content-Type", "application/json").get();

            int status = response.getStatus();
            String body = response.readEntity(String.class);

            if(status == 200){
                ColeccionDTO[] coleccionesResponse = objectMapper.readValue(body, ColeccionDTO[].class);
                colecciones = Arrays.stream(coleccionesResponse).map(Mapper::fromDTO).collect(Collectors.toList());
            }

            System.out.println("Importación de colecciones terminada con exito.");
        }
        catch (Exception e){
            e.printStackTrace();
            System.err.println("Error al conectar con el servicio Agregador: " + e.getMessage());
        }

        return colecciones;
    }

    public List<Solicitud> importarSolicitudes() throws JsonProcessingException {
        setupBus();
        List<Solicitud> solicitudes = new ArrayList<>();

        String agregadorPublicApiUrl = System.getenv("STATISTICS_PUBLIC_API_URL");

        WebClient client = WebClient.create(agregadorPublicApiUrl + "/api/solicitudes");
        client.getConfiguration().getHttpConduit().getClient().setReceiveTimeout(120000);

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        try{
            Response response = client.header("Content-Type", "application/json").get();

            int status = response.getStatus();
            String body = response.readEntity(String.class);

            if(status == 200){
                SolicitudDTO[] solicitudesResponse = objectMapper.readValue(body, SolicitudDTO[].class);
                solicitudes = Arrays.stream(solicitudesResponse).map(Mapper::fromDTO).collect(Collectors.toList());
            }

            System.out.println("Importación de solicitudes terminada con exito.");
        }
        catch (Exception e){
            e.printStackTrace();
            System.err.println("Error al conectar con el servicio Agregador: " + e.getMessage());
        }

        return solicitudes;
    }

    public List<Hecho> importarHechosColeccion(String handle) throws JsonProcessingException {
        setupBus();

        List<Hecho> hechos = new ArrayList<>();

        String agregadorPublicApiUrl = System.getenv("STATISTICS_PUBLIC_API_URL");

        WebClient clientHechos = WebClient.create(agregadorPublicApiUrl + "/api/colecciones/" + handle + "/hechos?modo=IRRESTRICTA");
        clientHechos.getConfiguration().getHttpConduit().getClient().setReceiveTimeout(120000);

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        try{
            Response response = clientHechos.header("Content-Type", "application/json").get();

            int status = response.getStatus();
            String body = response.readEntity(String.class);

            if(status == 200){
                HechoDTO[] hechosResponse = objectMapper.readValue(body, HechoDTO[].class);
                hechos = Arrays.stream(hechosResponse).map(Mapper::fromDTO).collect(Collectors.toList());
            }

            System.out.println("Importación de hechos terminada con exito.");

            return hechos;
        }
        catch (Exception e){
            e.printStackTrace();
            System.err.println("Error al conectar con el servicio de hechos: " + e.getMessage());
            return null;
        }
    }
}
