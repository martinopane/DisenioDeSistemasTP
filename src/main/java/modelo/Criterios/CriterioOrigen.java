package modelo.Criterios;

import modelo.Colecciones.Hecho;
import modelo.Colecciones.Origen;

public class CriterioOrigen {
    private Origen origen;

    public boolean cumpleCriterio(Hecho hecho) {
        return hecho.getOrigen().equals(origen);
    }
}
