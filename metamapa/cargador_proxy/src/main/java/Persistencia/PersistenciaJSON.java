package Persistencia;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.*;


public class PersistenciaJSON {
    private static final Path FILE = Paths.get("data/fuentesProxy.json");
    private static final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
            .create();

    public static void guardar(FuenteIntegrada fuente) {
        ArrayList<FuenteIntegrada> fuentes = (ArrayList<FuenteIntegrada>) leer();
        fuentes.add(fuente);
        guardar(fuentes);
    }

    public static void guardar(List<FuenteIntegrada> fuentes) {

        try {
            Files.createDirectories(FILE.getParent());
            String json = gson.toJson(fuentes);
            Files.writeString(FILE, json);
        } catch (IOException e) {
            throw new RuntimeException("Error al guardar fuentes proxy", e);
        }
    }

    public static List<FuenteIntegrada> leer() {
        try {
            if (!Files.exists(FILE)) return new ArrayList<>();
            String contenido = Files.readString(FILE);
            Type tipoLista = new TypeToken<List<FuenteIntegrada>>(){}.getType();
            return gson.fromJson(contenido, tipoLista);
        } catch (IOException e) {
            throw new RuntimeException("Error al leer fuentes proxy", e);
        }
    }

    public static void eliminar(String nombreFuente) {
        ArrayList<FuenteIntegrada> fuentes = (ArrayList<FuenteIntegrada>) leer();
        fuentes.removeIf(fuente -> fuente.getNombre().equals(nombreFuente));
        guardar(fuentes);
    }

    // Adaptador para serializar LocalDateTime
    static class LocalDateTimeAdapter implements JsonSerializer<LocalDateTime>, JsonDeserializer<LocalDateTime> {
        @Override
        public JsonElement serialize(LocalDateTime src, Type type, JsonSerializationContext ctx) {
            return new JsonPrimitive(src.toString());
        }
        @Override
        public LocalDateTime deserialize(JsonElement json, Type type, JsonDeserializationContext ctx)
                throws JsonParseException {
            return LocalDateTime.parse(json.getAsString());
        }
    }
}
