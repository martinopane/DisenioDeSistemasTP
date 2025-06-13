package clases;

public class CriterioTitulo {
    private String  titulo;

    public boolean cumpleCriterio(Hecho hecho) {
        return hecho.getTitulo().equalsIgnoreCase(titulo);
    }
}

