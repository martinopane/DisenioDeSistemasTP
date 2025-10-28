package Persistencia;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.util.Date;


@Entity
@Table(name = "EstadisticaHora")
public class EstadisticaHoraEntidad extends EstadisticaEntidad {
    private int hora;
    private int cantidad;
    @OneToOne
    private CategoriaEntidad categoria;

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticaHoraEntidad() {}

    public EstadisticaHoraEntidad(int hora, int cantidad, CategoriaEntidad categoria) {
        super();
        this.hora = hora;
        this.cantidad = cantidad;
        this.categoria = categoria;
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

