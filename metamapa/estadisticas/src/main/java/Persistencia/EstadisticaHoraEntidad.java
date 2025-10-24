package Persistencia;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.util.Date;


@Entity
@Table(name = "EstadisticaHora")
public class EstadisticaHoraEntidad extends EstadisticaEntidad {
    private int hora;
    private int cantidad;

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticaHoraEntidad() {}

    public EstadisticaHoraEntidad(int hora, int cantidad) {
        super();
        this.hora = hora;
        this.cantidad = cantidad;
    }

    public EstadisticaHoraEntidad(Date fecha) {
        super(fecha);
        this.hora = 0;
        this.cantidad = 0;
    }

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}

