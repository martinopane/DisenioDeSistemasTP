package clases;

public class CriterioCategoria {

    private Categoria categoria;

    public  boolean cumpleCriterio (Hecho hecho){
        return hecho.getCategoria().equals(categoria);
    }


}
