package modelo.SolicitudEliminacion;

import persistencia.RepositorioColecciones;
import jakarta.persistence.*;

public class DetectorSpam {
    private static DetectorSpam instancia;

    // Constructor privado para evitar instanciación externa
    private DetectorSpam() {
        // inicialización
    }

    public static DetectorSpam getInstancia() {
        if(instancia == null) {
            instancia = new DetectorSpam();
        }
        return instancia;
    }

    public boolean esSpam(String texto) {
        return true;
    }
}
