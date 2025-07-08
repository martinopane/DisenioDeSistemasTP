package clases.Criterios;

import clases.Colecciones.ExternalUbicacion;
import clases.Colecciones.Hecho;

public class CriterioUbicacion implements ExternalUbicacion, CriterioDePertenencia {

    public String ubicacion;

    public boolean cumpleCriterio(Hecho hecho) {

        return true;
    }

    public String getPais() {
        // TODO: Implementar llamada a la API externa para obtener el país según la ubicación
        throw new UnsupportedOperationException("Implementar integración con API externa para obtener el país");
    }

    public String getCiudad() {
        // TODO: Implementar llamada a la API externa para obtener la ciudad según la ubicación
        throw new UnsupportedOperationException("Implementar integración con API externa para obtener la ciudad");
    }

}
