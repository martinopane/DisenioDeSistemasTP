package modelo.Colecciones.Fuentes;

import modelo.Colecciones.Hecho;

import java.util.ArrayList;

public class Fuente {
    private String id;
    private TipoFuente tipo;
    private ArrayList<Hecho> hechos;

    public Fuente(String id, TipoFuente tipo) {
        this.id = id;
        this.tipo = tipo;
        this.hechos = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public TipoFuente getTipo() {
        return tipo;
    }

    public void setTipo(TipoFuente tipo) {
        this.tipo = tipo;
    }

    public ArrayList<Hecho> getHechos() {
        return hechos;
    }

    public void setHechos(ArrayList<Hecho> hechos) {
        this.hechos = hechos;
    }
}
