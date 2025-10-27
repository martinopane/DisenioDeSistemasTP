package modelo.Criterios;

import modelo.Colecciones.Categoria;
import modelo.Colecciones.Hecho;


public class CriterioCategoria implements CriterioDePertenencia {


    private String categoria;


    public CriterioCategoria(String categoria) {
        this.categoria = categoria;
    }


    @Override
    public boolean cumpleCriterio(Hecho hecho) {

        if (hecho.getCategoria() == null) {
            return false;
        }
        return hecho.getCategoria().getNombre().equalsIgnoreCase(this.categoria);
    }
}
