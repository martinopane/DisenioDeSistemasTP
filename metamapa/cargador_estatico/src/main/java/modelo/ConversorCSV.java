package modelo;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import persistencia.HechoDTO;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ConversorCSV implements Conversor {

    // Usamos @Override para asegurarnos de que estamos implementando correctamente el método de la interfaz.
    @Override
    public ArrayList<HechoDTO> convertirHechos(String  nombreArchivoClasspath) {
        ArrayList<HechoDTO> hechos = new ArrayList<>();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        Path path = Paths.get("/app/datasets/" + nombreArchivoClasspath);

        if (!Files.exists(path)) {
            System.err.println("Archivo no encontrado: " + path);
            return hechos;
        }


        // El try-with-resources se encarga de cerrar los streams automáticamente
        try (InputStream inputStream = Files.newInputStream(path)) {

            // Esta validación es CRUCIAL. Si el archivo no se encuentra, inputStream será null.
            /*if (inputStream == null) {
                System.err.println("FATAL: Archivo CSV no encontrado en el classpath: " + nombreArchivoClasspath);
                System.err.println("Asegúrate de que el archivo esté en 'src/main/resources/data/'");
                return hechos; // Devolvemos una lista vacía para no romper la aplicación
            }*/


            try (InputStreamReader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
                 CSVReader csvReader = new CSVReader(reader)) {

                List<String[]> todasLasFilas = csvReader.readAll();
                if (todasLasFilas.size() > 1) {
                    todasLasFilas.remove(0); // Remover encabezado
                }

                for (String[] fila : todasLasFilas) {
                    try {
                        if (fila.length < 6) continue;

                        HechoDTO dto = new HechoDTO();
                        dto.titulo = fila[0].trim();
                        dto.descripcion = fila[1].trim();
                        dto.categoria = fila[2].trim();
                        dto.latitud = Double.parseDouble(fila[3].trim());
                        dto.longitud = Double.parseDouble(fila[4].trim());
                        dto.fechaHecho = LocalDate.parse(fila[5].trim(), dateFormatter);
                        dto.origen = "DATASET";
                        hechos.add(dto);

                    } catch (Exception e) {
                        System.err.println("ADVERTENCIA: Ignorando línea mal formateada. Causa: " + e.getMessage());
                    }
                }
            }
        } catch (IOException | CsvException e) {
            System.err.println("Error grave al procesar el archivo CSV.");
            e.printStackTrace();
        }
        return hechos;
    }
}