package clases;

public class CriterioOrigen {
    private Origen origen;

    public boolean cumpleCriterio(Hecho hecho) {
        return hecho.getOrigen().equals(origen);
    }
}
