package modelo.Criterios;

import jakarta.persistence.Entity;
import modelo.Colecciones.Hecho;
import modelo.Colecciones.Origen;

@Entity
public class CriterioOrigen extends CriterioDePertenencia {
    private Origen origen;

    public CriterioOrigen(String criterio){
        //TODO: completar constructor criterio
    }

    public CriterioOrigen() {

    }

    public boolean cumpleCriterio(Hecho hecho) {
        return hecho.getOrigen().equals(origen);
    }
}
