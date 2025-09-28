package modelo;

import com.opencsv.CSVReader;
import persistencia.Hecho;

import java.io.InputStreamReader;
import java.io.FileReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.time.format.DateTimeFormatter;


public class ConversorCSV extends Conversor{

    @Override
    public ArrayList convertirHechos(Object objeto) {
        String archivoCSV = (String) objeto;

        ArrayList<Hecho> hechosLista = new ArrayList<>();

        try(CSVReader reader = new CSVReader(new FileReader(archivoCSV))){
                reader.readNext();

                String[] linea;
                while ((linea = reader.readNext()) != null) {
                    if (linea.length >= 6) {
                        Hecho hecho = new Hecho();

                        hecho.setTitulo(linea[0]);
                        hecho.setDescripcion(linea[1]);
                        hecho.setCategoria(linea[2]);
                        hecho.setLatitud((int) Double.parseDouble(linea[3]));
                        hecho.setLongitud((int) Double.parseDouble(linea[4]));

                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                        hecho.setFechaHecho(LocalDate.parse(linea[5], formatter));

                        hechosLista.add(hecho);

                    }
                }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return hechosLista;
    }

}
