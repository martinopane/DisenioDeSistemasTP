package clases.Criterios;

import clases.Colecciones.Hecho;
import clases.Colecciones.Origen;

public class CriterioOrigen {
    private Origen origen;

    public boolean cumpleCriterio(Hecho hecho) {
        return hecho.getOrigen().equals(origen);
    }
}
