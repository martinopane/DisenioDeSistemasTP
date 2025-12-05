package Modelo;

import java.util.ArrayList;
import java.util.Date;

public class Hecho {
    private int id;
    private Provincia provincia;
    private Categoria categoria;
    private Date fechaHecho;
    private ArrayList<Coleccion> colecciones = new ArrayList<>();
    private ArrayList<Solicitud> solicitudes = new ArrayList<>();

    public int obtenerHora(){
        return fechaHecho.getHours();
    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public Hecho(){

    }

    public Hecho(int id, Provincia provincia, Categoria categoria, Date fechaHecho, ArrayList<Coleccion> handles, ArrayList<Solicitud> solicitudes) {
        this.id = id;
        this.provincia = provincia;
        this.categoria = categoria;
        this.fechaHecho = fechaHecho;
        this.colecciones = handles;
        this.solicitudes = solicitudes;
    }

    public Hecho(int id, Provincia provincia, Categoria categoria, Date fechaHecho) {
        this.id = id;
        this.provincia = provincia;
        this.categoria = categoria;
        this.fechaHecho = fechaHecho;
        this.colecciones = new ArrayList<>();
        this.solicitudes = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public ArrayList<Coleccion> getColecciones() {
        return colecciones;
    }

    public void setColecciones(ArrayList<Coleccion> colecciones) {
        this.colecciones = colecciones;
    }

    public ArrayList<Solicitud> getSolicitudes() {
        return solicitudes;
    }

    public void setSolicitudes(ArrayList<Solicitud> solicitudes) {
        this.solicitudes = solicitudes;
    }
}
