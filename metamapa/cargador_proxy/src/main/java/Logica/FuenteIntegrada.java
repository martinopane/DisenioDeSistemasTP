package Logica;

public class FuenteIntegrada {
    private String url;
    private TipoFuente tipo;

    /* ---- CONSTRUCTORES, GETTERS Y SETTERS ---- */

    public FuenteIntegrada(String url, TipoFuente tipo) {
        this.url = url;
        this.tipo = tipo;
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
