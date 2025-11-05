package Modelo;

import java.util.ArrayList;
import java.util.Date;

public class Hecho {
    private String provincia;
    private Categoria categoria;
    private Date fechaHecho;
    private Boolean esSpam;
    private ArrayList<String> colecciones;

    public int obtenerHora(){
        return fechaHecho.getHours();
    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public Hecho(){

    }

    public Hecho(String provincia, Categoria categoria, Date fechaHecho, Boolean esSpam, ArrayList<String> handles) {
        this.provincia = provincia;
        this.categoria = categoria;
        this.fechaHecho = fechaHecho;
        this.esSpam = esSpam;
        this.colecciones = handles;
    }

    public Hecho(String provincia, Categoria categoria, Date fechaHecho, Boolean esSpam) {
        this.provincia = provincia;
        this.categoria = categoria;
        this.fechaHecho = fechaHecho;
        this.esSpam = esSpam;
        this.colecciones = new ArrayList<>();
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Date getFechaHecho() {
        return fechaHecho;
    }

    public void setFechaHecho(Date fechaHecho) {
        this.fechaHecho = fechaHecho;
    }

    public Boolean getEsSpam() {
        return esSpam;
    }

    public void setEsSpam(Boolean esSpam) {
        this.esSpam = esSpam;
    }

    public ArrayList<String> getColecciones() {
        return colecciones;
    }

    public void setColecciones(ArrayList<String> colecciones) {
        this.colecciones = colecciones;
    }
}
