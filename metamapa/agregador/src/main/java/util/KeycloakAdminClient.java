package util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class KeycloakAdminClient {


    private static final String KEYCLOAK_URL = System.getenv("KEYCLOAK_HOSTNAME_ADMIN") != null
            ? System.getenv("KEYCLOAK_HOSTNAME_ADMIN")
            : "http://keycloak:8080";

    private static final String REALM = "metamapa"; // Realm del proyecto
    private static final String ADMIN_CLIENT_ID = "admin-cli";


    private static final String ADMIN_USERNAME = System.getenv("KEYCLOAK_BOOTSTRAP_ADMIN_USERNAME") != null
            ? System.getenv("KEYCLOAK_BOOTSTRAP_ADMIN_USERNAME")
            : "admin";

    private static final String ADMIN_PASSWORD = System.getenv("KEYCLOAK_BOOTSTRAP_ADMIN_PASSWORD") != null
            ? System.getenv("KEYCLOAK_BOOTSTRAP_ADMIN_PASSWORD")
            : "admin";

    private static final HttpClient client = HttpClient.newHttpClient();
    private static final ObjectMapper mapper = new ObjectMapper();


    private static String obtenerAdminToken() {
        try {
            Map<String, String> formData = new HashMap<>();
            formData.put("client_id", ADMIN_CLIENT_ID);
            formData.put("username", ADMIN_USERNAME);
            formData.put("password", ADMIN_PASSWORD);
            formData.put("grant_type", "password");

            String form = formData.entrySet().stream()
                    .map(e -> e.getKey() + "=" + java.net.URLEncoder.encode(e.getValue(), StandardCharsets.UTF_8))
                    .collect(Collectors.joining("&"));

            // El token de admin se obtiene del realm 'master'
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(KEYCLOAK_URL + "/realms/master/protocol/openid-connect/token"))
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .POST(HttpRequest.BodyPublishers.ofString(form))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                System.err.println("Error obteniendo token admin Keycloak (" + response.statusCode() + "): " + response.body());
                return null;
            }

            JsonNode json = mapper.readTree(response.body());
            return json.get("access_token").asText();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    public static boolean eliminarUsuarioKeycloak(String userIdKeycloak) {
        String token = obtenerAdminToken();
        if (token == null) return false;

        try {
            String url = KEYCLOAK_URL + "/admin/realms/" + REALM + "/users/" + userIdKeycloak;

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Authorization", "Bearer " + token)
                    .DELETE()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // 204: Eliminado OK, 200: OK, 404: No existía (lo tomamos como éxito para consistencia)
            if (response.statusCode() == 204 || response.statusCode() == 200 || response.statusCode() == 404) {
                System.out.println("Usuario eliminado de Keycloak exitosamente (o no existía). ID: " + userIdKeycloak);
                return true;
            } else {
                System.err.println("Error borrando usuario Keycloak: " + response.statusCode() + " " + response.body());
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}