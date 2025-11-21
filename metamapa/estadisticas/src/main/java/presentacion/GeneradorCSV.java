package presentacion;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class GeneradorCSV {
    private String file;
    private String headers;
    private String data;

    public static void generarCSV(List<Map<String, Object>> datos, String rutaArchivo) throws IOException {
        if (datos.isEmpty()) return;

        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(rutaArchivo))) {
            // encabezado
            Set<String> columnas = datos.get(0).keySet();
            writer.write(String.join(",", columnas));
            writer.newLine();

            // filas
            for (Map<String, Object> fila : datos) {
                List<String> valores = new ArrayList<>();
                for (String col : columnas) {
                    Object val = fila.getOrDefault(col, "");
                    valores.add(val.toString().replace(",", ";"));
                }
                writer.write(String.join(",", valores));
                writer.newLine();
            }
        }
    }
}
