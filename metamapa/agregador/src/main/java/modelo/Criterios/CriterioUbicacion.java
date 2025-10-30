package modelo.Criterios;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import modelo.Colecciones.ExternalUbicacion;
import modelo.Colecciones.Hecho;
import modelo.Colecciones.Ubicacion;

@Entity
public class CriterioUbicacion extends CriterioDePertenencia {

    @ManyToOne
    @JoinColumn(name = "ubicacion_id")
    public Ubicacion ubicacion;

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

    public boolean cumpleCriterio(Hecho hecho) {

        return true;
    }

}
