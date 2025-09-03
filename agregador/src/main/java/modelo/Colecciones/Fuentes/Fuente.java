package modelo.Colecciones.Fuentes;

public class Fuente {
    private String id;
    private TipoFuente tipo;

    public Fuente(String id, TipoFuente tipo) {
        this.id = id;
        this.tipo = tipo;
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
}
