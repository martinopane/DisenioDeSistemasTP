package modelo;

import java.util.ArrayList;
import java.util.Date;

public class ConexionFileServer {
    private Conversor conversor;

    public ArrayList descargarDataset(String nombreArchivo) {
        ArrayList hechos = conversor.convertirHechos(nombreArchivo);
        return hechos;
    }

    public void agregarDataset(String nombreArchivo) {

    }

    public ArrayList<String> ultimosDatasets(Date fechaInicio){
        return null;
    }
}
