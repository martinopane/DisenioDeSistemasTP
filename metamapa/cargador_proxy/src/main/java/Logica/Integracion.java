package Logica;

import Modelo.Hecho;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.ArrayList;

public class Integracion {
    private TipoIntegracion tipoIntegracion;
    private String url;

    public ArrayList<Hecho> importarHechos() throws JsonProcessingException {
        return tipoIntegracion.importarHechos(url);
    }

    /* ---- CONSTRUCTORES, GETTERS Y SETTERS ---- */

    public Integracion(String url) {
        this.url = url;
    }

    public Integracion(TipoIntegracion tipoIntegracion, String url) {
        this.tipoIntegracion = tipoIntegracion;
        this.url = url;
    }

    public TipoIntegracion getTipoIntegracion() {
        return tipoIntegracion;
    }

    public void setTipoIntegracion(TipoIntegracion tipoIntegracion) {
        this.tipoIntegracion = tipoIntegracion;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
