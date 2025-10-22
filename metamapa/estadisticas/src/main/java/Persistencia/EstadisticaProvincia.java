package Persistencia;

import Modelo.Estadistica;
import Modelo.Hecho;
import jakarta.persistence.Entity;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.OneToOne;

import java.util.Date;

@MappedSuperclass
public class EstadisticaProvincia extends Estadistica {
    @OneToOne
    private Provincia provincia;
    private int cantidad;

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
