package modelo.Fuentes;

import java.time.LocalDate;

import modelo.Colecciones.Categoria;
import modelo.Colecciones.Hecho;
import modelo.Colecciones.Ubicacion;
import com.opencsv.CSVReader;

import java.io.FileReader;
import java.util.ArrayList;
import java.time.format.DateTimeFormatter;





public class DatasetCSV extends FuenteEstatica {
    @Override
    public ArrayList importarHechos(Object objeto) {
        String archivoCSV = (String) objeto;

        ArrayList<Hecho> hechosLista = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new FileReader(archivoCSV))) {
            // Saltamos la primera línea (encabezados)
            reader.readNext();

            String[] linea;
            while ((linea = reader.readNext()) != null) {
                if (linea.length >= 6) {
                    Hecho hecho = new Hecho();
                    Ubicacion ubicacion = new Ubicacion(Double.parseDouble(linea[3]), Double.parseDouble(linea[4]), null,null, null);
                    Categoria categoria = new Categoria(linea[2]);

                    hecho.setTitulo(linea[0]);
                    hecho.setDescripcion(linea[1]);
                    categoria.setNombre(linea[2]);
                    ubicacion.setLatitud(Double.parseDouble(linea[3]));
                    ubicacion.setLongitud(Double.parseDouble(linea[4]));

                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    hecho.setFechaHecho(LocalDate.parse(linea[5], formatter));

                    hecho.setCategoria(categoria);
                    hecho.setUbicacion(ubicacion);
                    hechosLista.add(hecho);

                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return hechosLista;
    }

}





