package Modelo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Hecho {
    private Provincia provincia;
    private Categoria categoria;
    private Date fechaHecho;
    private int cantidadSpam;

    public int obtenerHora(){
        return fechaHecho.getHours();
    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public Hecho(){

    }

    public Hecho(Provincia provincia, Categoria categoria, Date fechaHecho) {
        this.provincia = provincia;
        this.categoria = categoria;
        this.fechaHecho = fechaHecho;
        this.cantidadSpam = 0;
    }

    public Hecho(Provincia provincia, Categoria categoria, Date fechaHecho, int cantidadSpam) {
        this.provincia = provincia;
        this.categoria = categoria;
        this.fechaHecho = fechaHecho;
        this.cantidadSpam = cantidadSpam;
    }

    public Provincia getProvincia() {
        return provincia;
    }

    public void setProvincia(Provincia provincia) {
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

    public int getCantidadSpam() {
        return cantidadSpam;
    }

    public void setCantidadSpam(int cantidadSpam) {
        this.cantidadSpam = cantidadSpam;
    }
}
