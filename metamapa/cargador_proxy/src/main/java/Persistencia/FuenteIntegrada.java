package Persistencia;

public class FuenteIntegrada {
    private String nombre;
    private String url;
    private TipoFuente tipo;

    /* ---- CONSTRUCTORES, GETTERS Y SETTERS ---- */

    public FuenteIntegrada(String nombre, String url, TipoFuente tipo) {
        this.nombre = nombre;
        this.url = url;
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public TipoFuente getTipo() {
        return tipo;
    }

    public void setTipo(TipoFuente tipo) {
        this.tipo = tipo;
    }

    /* ------------------------------------------ */
}
