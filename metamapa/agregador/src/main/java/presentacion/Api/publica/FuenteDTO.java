package presentacion.Api.publica;

import modelo.Colecciones.Fuentes.TipoFuente;

public class FuenteDTO {
    private long id;
    private String url;
    private TipoFuente tipoFuente;

    public FuenteDTO(long id, String url, TipoFuente tipoFuente) {
        this.id = id;
        this.url = url;
        this.tipoFuente = tipoFuente;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public TipoFuente getTipoFuente() {
        return tipoFuente;
    }

    public void setTipoFuente(TipoFuente tipoFuente) {
        this.tipoFuente = tipoFuente;
    }
}
