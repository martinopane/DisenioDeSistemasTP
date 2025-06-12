package clases;

import java.util.ArrayList;
import java.util.List;

public interface Repository {

    public static ArrayList<Hecho> getHechos() {
        return new ArrayList<>();
    }

    public static boolean actualizarHecho(Hecho hecho, Hecho hechoAnterior) {
       return true;
    }

    public static List<SolicitudEliminacion> getSolicitudes() {
        return new ArrayList<>();
    }

}
