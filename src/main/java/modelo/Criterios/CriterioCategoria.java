package modelo.Criterios;

import modelo.Colecciones.Categoria;
import modelo.Colecciones.Hecho;

public class CriterioCategoria {

    private Categoria categoria;

    public  boolean cumpleCriterio (Hecho hecho){
        return hecho.getCategoria().equals(categoria);
    }


}
