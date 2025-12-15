package modelo.SolicitudEliminacion;

import persistencia.RepositorioColecciones;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

public class DetectorSpam {
    private static DetectorSpam instancia;
    private List<String> palabrasClave;

    private DetectorSpam() {
        palabrasClave = new ArrayList<>();

        palabrasClave.add("viagra");
        palabrasClave.add("oferta");
        palabrasClave.add("gratis");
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

        String descripcionLower = descripcion.toLowerCase();

        for (String palabra : palabrasClave) {
            if (descripcionLower.contains(palabra)) {
                System.out.println("DETECTÉ SPAM");
                return true;
            }
        }
        System.out.println("NO DETECTÉ SPAM");
        // Si no encontró ninguna, no es spam
        return false;
    }

}

