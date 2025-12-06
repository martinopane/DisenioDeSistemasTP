package modelo.Criterios;

import jakarta.persistence.Entity;
import modelo.Colecciones.Categoria;
import modelo.Colecciones.Hecho;

@Entity
public class CriterioCategoria extends CriterioDePertenencia {


    private String categoria;


    public CriterioCategoria(String categoria) {
        this.categoria = categoria;
    }

    public CriterioCategoria() {

    }


    @Override
    public boolean cumpleCriterio(Hecho hecho) {

        if (hecho == null || hecho.getCategoria() == null || hecho.getCategoria().getNombre() == null) {
            return false;
        }
        return hecho.getCategoria().getNombre().equals(this.categoria);
    }
}
