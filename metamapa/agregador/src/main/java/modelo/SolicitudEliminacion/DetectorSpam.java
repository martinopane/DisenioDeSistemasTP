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

    public Boolean esSpam(String descripcion) {

        // Esto nos permite crear solicitudes normales sin que sean rechazadas.
        if (descripcion == null || descripcion.trim().isEmpty()) {
            return false;
        }
        return descripcion.toLowerCase().contains("soy un spam");
    }
}
