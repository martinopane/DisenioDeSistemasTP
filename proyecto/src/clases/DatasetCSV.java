package clases;

import java.util.List;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;


public class DatasetCSV extends FuenteEstatica{
    @Override
    public List<Hecho> importarHechos(Object objeto){
        String link = (String) objeto;
        return null;
    }

    public void leerCSV() {
        String archivoCSV = "ruta/del/archivo.csv";
        try (CSVReader reader = new CSVReader(new FileReader(archivoCSV))) {
            String[] linea;
            while ((linea = reader.readNext()) != null) {
                for (String campo : linea) {
                    System.out.print(campo + " ");
                }
                System.out.println();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


