package persistencia;

import modelo.Hecho;

import java.util.ArrayList;

public class RepositorioHechos {
    private static RepositorioHechos instancia;

    private RepositorioHechos() {

    }

    public static RepositorioHechos get() {
        if (instancia == null) {
            instancia = new RepositorioHechos();
        }
        return instancia;
    }

    public ArrayList<Hecho> obtenerHechos(){
        return null;
    }
}
