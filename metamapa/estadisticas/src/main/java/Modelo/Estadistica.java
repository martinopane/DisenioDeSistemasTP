package Modelo;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;


@MappedSuperclass
public abstract class Estadistica {
    @CreationTimestamp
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
