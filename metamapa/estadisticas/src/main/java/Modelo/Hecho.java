package Modelo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Hecho {
    private String provincia;
    private String categoria;
    private Date fechaHecho;
    private int cantidadSpam;
    private ArrayList<String> colecciones;

    public int obtenerHora(){
        return fechaHecho.getHours();
    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public Hecho(){

    }

    public Hecho(String provincia, String categoria, Date fechaHecho) {
        this.provincia = provincia;
        this.categoria = categoria;
        this.fechaHecho = fechaHecho;
        this.cantidadSpam = 0;
        this.colecciones = new ArrayList<>();
    }

    public Hecho(String provincia, String categoria, Date fechaHecho, int cantidadSpam) {
        this.provincia = provincia;
        this.categoria = categoria;
        this.fechaHecho = fechaHecho;
        this.cantidadSpam = cantidadSpam;
        this.colecciones = new ArrayList<>();
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Date getFechaHecho() {
        return fechaHecho;
    }

    public void setFechaHecho(Date fechaHecho) {
        this.fechaHecho = fechaHecho;
    }

    public int getCantidadSpam() {
        return cantidadSpam;
    }

    public void setCantidadSpam(int cantidadSpam) {
        this.cantidadSpam = cantidadSpam;
    }

    public ArrayList<String> getColecciones() {
        return colecciones;
    }

    public void setColecciones(ArrayList<String> colecciones) {
        this.colecciones = colecciones;
    }
}
