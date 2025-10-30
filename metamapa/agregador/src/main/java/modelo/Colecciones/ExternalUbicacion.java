package modelo.Colecciones;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

public class ExternalUbicacion {
    private static ExternalUbicacion instancia;

    // HttpClient y ObjectMapper son thread-safe y reutilizables
    private static final HttpClient httpClient = HttpClient.newHttpClient();
    private static final ObjectMapper objectMapper = new ObjectMapper();

    private ExternalUbicacion() {
        // Constructor privado del Singleton
    }

    public static ExternalUbicacion getInstancia() {
        if (instancia == null) {
            instancia = new ExternalUbicacion();
        }
        return instancia;
    }

    /**
     * Llama a la API de Nominatim (OpenStreetMap) para obtener datos de ubicación.
     * @param latitud Latitud
     * @param longitud Longitud
     * @return Un objeto Ubicacion populado con pais, provincia y localidad.
     */
    public Ubicacion obtenerUbicacionNormalizada(Double latitud, Double longitud) {

        Ubicacion ubicacion = new Ubicacion(latitud, longitud);

        try {
            // 1. Construir la URL de la API de Nominatim
            String url = String.format(
                    "https://nominatim.openstreetmap.org/reverse?format=jsonv2&lat=%s&lon=%s&accept-language=es",
                    latitud,
                    longitud
            );


            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("User-Agent", "MetaMapa-TPA-DDSI-UTN (Contacto: jeviril645@dwakm.com)")
                    .GET()
                    .build();


            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {

                NominatimResponse nominatimResponse = objectMapper.readValue(response.body(), NominatimResponse.class);

                if (nominatimResponse != null && nominatimResponse.address != null) {
                    ubicacion.setPais(nominatimResponse.address.country);
                    ubicacion.setProvincia(nominatimResponse.address.state);


                    String localidad = nominatimResponse.address.city;
                    if (localidad == null) localidad = nominatimResponse.address.town;
                    if (localidad == null) localidad = nominatimResponse.address.village;

                    ubicacion.setLocalidad(localidad);
                }
            } else {
                System.err.println("Error al llamar a Nominatim API: " + response.statusCode());
            }

        } catch (Exception e) {
            System.err.println("Excepción al normalizar ubicación: " + e.getMessage());

        }

        return ubicacion;
    }



    @JsonIgnoreProperties(ignoreUnknown = true)
    private static class NominatimResponse {
        public Address address;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    private static class Address {
        public String country;
        public String state;
        public String city;
        public String town;
        public String village;
    }


}