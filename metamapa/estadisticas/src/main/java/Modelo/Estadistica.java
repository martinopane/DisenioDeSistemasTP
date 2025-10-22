package Modelo;

import jakarta.persistence.*;

import java.util.Date;


public abstract class Estadistica {
    private long id;
    private Date fecha;

    public void calcularEstadistica(Hecho hecho){

    }

    public void generarCSV(){

    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public Estadistica(){}

    public Estadistica(Date fecha) {
        this.fecha = fecha;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
}
