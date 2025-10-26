package modelo;

import persistencia.HechoDTO;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ServicioCargaEstatica {
    private final List<HechoDTO> hechosEnMemoria = new ArrayList<>();

    public ServicioCargaEstatica() {
        cargarHechosDesdeCSV();
    }

    private void cargarHechosDesdeCSV() {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("data/desastres_tecnologicos_argentina.csv")) {
            if (inputStream == null) {
                System.err.println("Archivo CSV no encontrado en el classpath.");
                return;
            }

            List<String> lineas = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))
                    .lines().collect(Collectors.toList());

            if (lineas.size() <= 1) return;

            char delimitador = lineas.get(0).contains(";") ? ';' : ',';
            String regex = delimitador + "(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)";

            for (int i = 1; i < lineas.size(); i++) {
                try {
                    String[] datos = lineas.get(i).split(regex, -1);
                    if (datos.length < 6) continue;

                    HechoDTO hecho = new HechoDTO();
                    hecho.titulo = datos[0].replace("\"", "").trim();
                    hecho.descripcion = datos[1].replace("\"", "").trim();
                    hecho.categoria = datos[2].replace("\"", "").trim();
                    hecho.latitud = Double.parseDouble(datos[3].replace("\"", "").trim());
                    hecho.longitud = Double.parseDouble(datos[4].replace("\"", "").trim());
                    hecho.fechaHecho = LocalDate.parse(datos[5].replace("\"", "").trim(), dateFormatter);
                    hecho.pais = "Argentina";
                    hecho.ciudad = "Desconocido";
                    hecho.localidad = "Desconocido";

                    hechosEnMemoria.add(hecho);
                } catch (Exception e) {
                    System.err.println("ADVERTENCIA: Ignorando línea mal formateada N°" + (i + 1) + ". Causa: " + e.getMessage());
                }
            }
            System.out.println("Carga estática completada. " + hechosEnMemoria.size() + " hechos cargados en memoria.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<HechoDTO> getHechos() {
        return this.hechosEnMemoria;
    }
}