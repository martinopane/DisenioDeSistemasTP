package modelo.Criterios;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import modelo.Colecciones.ExternalUbicacion;
import modelo.Colecciones.Hecho;
import modelo.Colecciones.Ubicacion;

@Entity
public class CriterioUbicacion extends CriterioDePertenencia {

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "ubicacion_id")
    public Ubicacion ubicacion;

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

    public boolean cumpleCriterio(Hecho hecho) {
        if (ubicacion.getPais() != null && !ubicacion.getPais().equalsIgnoreCase(hecho.getUbicacion().getPais()))
            return false;

        if (ubicacion.getProvincia() != null && !ubicacion.getProvincia().equalsIgnoreCase(hecho.getUbicacion().getProvincia()))
            return false;

        if (ubicacion.getLocalidad() != null && !ubicacion.getLocalidad().equalsIgnoreCase(hecho.getUbicacion().getLocalidad()))
            return false;

        return true;
    }

}
