package modelo.Normalizacion;

import modelo.Colecciones.Categoria;
import modelo.Colecciones.Hecho;
import persistencia.RepositorioCategorias;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.*;
import java.io.InputStream;


public class NormalizarCategoria implements Normalizador {

    //CONFIGURACIÓN
    private static final String API_TOKEN = "Bearer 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";

    private static final String API_URL = "https://router.huggingface.co/hf-inference/models/sentence-transformers/paraphrase-multilingual-MiniLM-L12-v2";

    // ARCHIVO EN RESOURCES
    private static final String ARCHIVO_SINONIMOS = "sinonimos_categoria.json";

    // MAPA MANUAL
    private static final Map<String, String> diccionarioManual = new HashMap<>();

    // CACHÉ DINÁMICA
    private static final Map<String, String> cache = Collections.synchronizedMap(
            new LinkedHashMap< String, String>(1000, 0.75f, true) {
                @Override
                protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
                    return size() > 1000;
                }
            }
    );

    // LISTA DE CATEGORIAS OFICIALES (DEL JSON)
    private static final List<String> CATEGORIAS_OFICIALES = new ArrayList<>();

    private static final HttpClient client = HttpClient.newHttpClient();
    private static final ObjectMapper mapper = new ObjectMapper();

    private RepositorioCategorias repoCategorias;

    // CARGA INICIAL
    static {
        cargarReglasDesdeJSON();
    }

    public NormalizarCategoria(RepositorioCategorias repoCategorias) {
        this.repoCategorias = repoCategorias;
    }

    @Override
    public void normalizar(Hecho hechoExterno) {
        if (hechoExterno.getCategoria() != null) {
            String nombreOriginal = hechoExterno.getCategoria().getNombre();
            String nombreNormalizado = this.normalizar(nombreOriginal);

            if (!nombreOriginal.equalsIgnoreCase(nombreNormalizado)) {
                System.out.println("Normalizando categoría: '" + nombreOriginal + "' -> '" + nombreNormalizado + "'");
                hechoExterno.getCategoria().setNombre(nombreNormalizado);
            }
        }
    }

    public String normalizar(String categoriaEntrada) {
        if (categoriaEntrada == null || categoriaEntrada.trim().isEmpty()) {
            return "Otros";
        }

        String entrada = categoriaEntrada.trim();
        String entradaLower = entrada.toLowerCase();

        // 1. REGLAS DE NEGOCIO (JSON)
        if (diccionarioManual.containsKey(entradaLower)) {
            return diccionarioManual.get(entradaLower);
        }

        // 1. VERIFICAR SI CONOCEMOS LA PALABRA (CACHÉ)
        if (cache.containsKey(entrada.toLowerCase())) {
            return cache.get(entrada.toLowerCase());
        }

        // 3. FILTRO LÓGICO DE PALABRAS CLAVE
        if (entradaLower.contains("incendio") || entradaLower.contains("fuego") ||
                entradaLower.contains("quema") || entradaLower.contains("llamas")) {
            return "INCENDIO";
        }


        if (entradaLower.contains("choque") || entradaLower.contains("colisión") ||
                entradaLower.contains("vuelco") || entradaLower.contains("atropell") ||
                entradaLower.contains("siniestro vial")) {
            return "ACCIDENTE DE TRÁNSITO";
        }


        if (entradaLower.contains("robo") || entradaLower.contains("hurto") ||
                entradaLower.contains("asalto") || entradaLower.contains("ladrón") ||
                entradaLower.contains("motochorro") || entradaLower.contains("tiroteo") ||
                entradaLower.contains("disparo") || entradaLower.contains("arma")) {
            return "INSEGURIDAD";
        }

        if (entradaLower.contains("inund") || entradaLower.contains("anega") ||
                entradaLower.contains("desborde de río") || entradaLower.contains("evacuados por agua")) {
            return "INUNDACIÓN";
        }

        if (entradaLower.contains("caño roto") || entradaLower.contains("pérdida de agua") ||
                entradaLower.contains("cloaca") || entradaLower.contains("aguas servidas") ||
                entradaLower.contains("sin agua") || entradaLower.contains("corte de agua")) {
            return "AGUA, CLOACAS Y DRENAJES";
        }

        if (entradaLower.contains("piquete") || entradaLower.contains("marcha") ||
                entradaLower.contains("manifestación") || entradaLower.contains("corte de calle") ||
                entradaLower.contains("acampe")) {
            return "MANIFESTACIÓN SOCIAL";
        }

        if (entradaLower.contains("semaforo") || entradaLower.contains("semáforo")) {
            return "SENALIZACIÓN Y SEMÁFOROS";
        }

        if (entradaLower.contains("luz") || entradaLower.contains("alumbrado") ||
                entradaLower.contains("sin energía") ||
                entradaLower.contains("cable caído") || entradaLower.contains("corte de electricidad")) {
            return "ALUMBRADO Y ENERGÍA";
        }

        if (entradaLower.contains("dengue") || entradaLower.contains("ratas") ||
                entradaLower.contains("roedores") || entradaLower.contains("plaga")) {
            return "SALUD PÚBLICA";
        }

        if (entradaLower.contains("apagón") || entradaLower.contains("apagon")){
            return "APAGÓN";
        }

        // 4. CONSULTAR LA IA (HUGGING FACE)
        String mejorCoincidencia = consultarIA(entrada);

        // 5. GUARDA EN MEMORIA PARA LA PROXIMA VEZ
        cache.put(entradaLower, mejorCoincidencia);

        return mejorCoincidencia;
    }

    // CARGA DEL JSON
    private static void cargarReglasDesdeJSON() {
        try (InputStream is = NormalizarCategoria.class.getClassLoader().getResourceAsStream(ARCHIVO_SINONIMOS)) {
            if (is == null) {
                System.err.println("ERROR: No se encontró el archivo " + ARCHIVO_SINONIMOS + " en resources.");
                return;
            }

            JsonNode root = mapper.readTree(is);
            Iterator<Map.Entry<String, JsonNode>> fields = root.fields();

            while (fields.hasNext()) {
                Map.Entry<String, JsonNode> field = fields.next();
                String key = field.getKey();
                JsonNode value = field.getValue();

                if (key.equals("child_to_parent")) {
                    // Caso A: Mapeo directo "Variante": "Oficial"
                    Iterator<Map.Entry<String, JsonNode>> mappings = value.fields();
                    while (mappings.hasNext()) {
                        Map.Entry<String, JsonNode> mapping = mappings.next();
                        diccionarioManual.put(mapping.getKey().toLowerCase(), mapping.getValue().asText());
                    }
                } else if (value.isArray()) {
                    // Caso B: Lista de variantes "Oficial": ["var1", "var2"]
                    // 1. Agregamos la categoría oficial a la lista maestra
                    if (!CATEGORIAS_OFICIALES.contains(key)) {
                        CATEGORIAS_OFICIALES.add(key);
                    }

                    // 2. Mapeamos cada variante a la oficial
                    for (JsonNode variante : value) {
                        diccionarioManual.put(variante.asText().toLowerCase(), key);
                    }
                    // 3. La oficial se mapea a sí misma
                    diccionarioManual.put(key.toLowerCase(), key);
                }
            }
            System.out.println(" Reglas de normalización cargadas. Total entradas: " + diccionarioManual.size());
            System.out.println(" Categorías Oficiales detectadas: " + CATEGORIAS_OFICIALES);

        } catch (Exception e) {
            System.err.println("Error leyendo JSON de sinónimos: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private String consultarIA(String frase) {
        // 1. Rate Limiter Preventivo
        try { Thread.sleep(1000); } catch (InterruptedException e) {}

        int intentos = 0;
        int maxIntentos = 3;

        while (intentos < maxIntentos) {
            try {
                // Validación rápida
                if (CATEGORIAS_OFICIALES.isEmpty()) return null;

                // 2. Construcción del JSON
                Map<String, Object> inputs = new HashMap<>();
                inputs.put("source_sentence", frase);
                inputs.put("sentences", CATEGORIAS_OFICIALES);

                Map<String, Object> payload = new HashMap<>();
                payload.put("inputs", inputs);

                String jsonBody = mapper.writeValueAsString(payload);

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(API_URL))
                        .header("Authorization", API_TOKEN)
                        .header("Content-Type", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                        .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

                // 3. Manejo de Respuesta Exitosa
                if (response.statusCode() == 200) {
                    double[] scores = mapper.readValue(response.body(), double[].class);
                    int mejorIndice = -1;
                    double mejorScore = -1.0;

                    for (int i = 0; i < scores.length; i++) {
                        if (scores[i] > mejorScore) {
                            mejorScore = scores[i];
                            mejorIndice = i;
                        }
                    }

                    if (mejorIndice != -1 && mejorScore > 0.25) {
                        return CATEGORIAS_OFICIALES.get(mejorIndice);
                    }

                    return null;
                }

                //MANEJO DE 429 O 503
                else if (response.statusCode() == 429 || response.statusCode() == 503) {
                    System.out.println(" API saturada (Code " + response.statusCode() + "). Esperando 5 segundos...");
                    Thread.sleep(5000);
                    intentos++;
                }

                else {
                    System.err.println(" Error API HuggingFace (" + response.statusCode() + "): " + response.body());
                    return null;
                }

            } catch (Exception e) {
                e.printStackTrace();
                intentos++;
                try { Thread.sleep(2000); } catch (InterruptedException ex) {}
            }
        }

        return null;
    }

    // METODO MAIN PARA PRUEBA RAPIDA DE LA API

    public static void main(String[] args) {
        System.out.println("Iniciando prueba manual de NormalizarCategoria con IA...");

        // 1. Instanciamos la clase (pasamos null al repositorio porque no vamos a guardar en BD)
        NormalizarCategoria normalizador = new NormalizarCategoria(null);

        // 2. Definimos una frase dificil que no esté en el JSON.
        String frasePrueba = "se corto la luz en todo el barrio";

        System.out.println(" Entrada: '" + frasePrueba + "'");
        System.out.println(" Consultando a Hugging Face (esto puede tardar unos segundos)...");

        // 3. Ejecutamos la normalización
        String resultado = normalizador.normalizar(frasePrueba);

        // 4. Mostramos el resultado
        System.out.println("------------------------------------------------");
        System.out.println(" Resultado: '" + resultado + "'");
        System.out.println("------------------------------------------------");

        // Verificación visual
        if ("ALUMBRADO Y ENERGÍA".equalsIgnoreCase(resultado)) {
            System.out.println(" ¡PRUEBA EXITOSA! La IA entendió el contexto.");
        } else if (resultado == null || resultado.equalsIgnoreCase(frasePrueba)) {
            System.out.println(" FALLO: La IA no respondió o devolvió error (Revisar Token/Internet).");
        } else {
            System.out.println(" Resultado inesperado: La IA devolvió otra categoría.");
        }
    }

}