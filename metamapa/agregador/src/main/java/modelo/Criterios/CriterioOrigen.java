package modelo.Criterios;

import jakarta.persistence.Entity;
import modelo.Colecciones.Hecho;
import modelo.Colecciones.Origen;

@Entity
public class CriterioOrigen extends CriterioDePertenencia {
    private Origen origen;

    public boolean cumpleCriterio(Hecho hecho) {
        return hecho.getOrigen().equals(origen);
    }
}
