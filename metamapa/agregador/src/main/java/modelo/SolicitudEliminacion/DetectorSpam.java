package modelo.SolicitudEliminacion;

import persistencia.RepositorioColecciones;
import jakarta.persistence.*;

public class DetectorSpam {
    private static DetectorSpam instancia;

    private DetectorSpam() {

    }

    public static DetectorSpam getInstancia() {
        if(instancia == null) {
            instancia = new DetectorSpam();
        }
        return instancia;
    }

    public Boolean esSpam(String descripcion) {


        if (descripcion == null || descripcion.trim().isEmpty()) {
            return false;
        }
        return descripcion.toLowerCase().contains("soy un spam");
    }
}
