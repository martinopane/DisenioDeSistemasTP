package modelo.Fuentes;

import modelo.Colecciones.Hecho;
import modelo.SolicitudEliminacion.SolicitudEliminacion;

import java.util.ArrayList;
import java.util.List;

public interface Repository {

    public static ArrayList<Hecho> getHechos() {
        return new ArrayList<>();
    }

    public static boolean actualizarHecho(Hecho hecho) {
       return true;
    }

    public static List<SolicitudEliminacion> getSolicitudes() {
        return new ArrayList<>();
    }

}
