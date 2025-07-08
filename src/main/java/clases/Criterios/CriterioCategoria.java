package clases.Criterios;

import clases.Colecciones.Categoria;
import clases.Colecciones.Hecho;

public class CriterioCategoria {

    private Categoria categoria;

    public  boolean cumpleCriterio (Hecho hecho){
        return hecho.getCategoria().equals(categoria);
    }


}
