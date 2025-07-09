package modelo.Criterios;

import modelo.Colecciones.ExternalUbicacion;
import modelo.Colecciones.Hecho;
import modelo.Colecciones.Ubicacion;

public class CriterioUbicacion implements CriterioDePertenencia {

    public Ubicacion ubicacion;

    public boolean cumpleCriterio(Hecho hecho) {

        return true;
    }

}
