package Modelo;

import jakarta.persistence.*;

import java.util.Date;

@Entity
public class EstadisticaProvincia extends Estadistica {
    @OneToOne
    private Provincia provincia;
    private int cantidad;


    @Override
    public void calcularEstadistica(Hecho hecho) {
        if(hecho.getProvincia().equals(provincia.getNombre())){
            cantidad++;
        }
    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticaProvincia() {

    }

    public EstadisticaProvincia(Date fecha, Provincia provincia, int cantidad) {
        super(fecha);
        this.provincia = provincia;
        this.cantidad = cantidad;
    }

    public Provincia getProvincia() {
        return provincia;
    }

    public void setProvincia(Provincia provincia) {
        this.provincia = provincia;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
