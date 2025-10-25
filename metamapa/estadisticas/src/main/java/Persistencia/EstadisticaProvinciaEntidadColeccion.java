package Persistencia;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.Date;

@Entity
@Table(name = "EstadisticaProvinciaColeccion")
public class EstadisticaProvinciaEntidadColeccion extends EstadisticaProvinciaEntidad {
    @ManyToOne
    @JoinColumn(name = "coleccion_id")
    private ColeccionEntidad coleccion;

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticaProvinciaEntidadColeccion() {

    }

    public EstadisticaProvinciaEntidadColeccion(ProvinciaEntidad provinciaEntidad, int cantidad, ColeccionEntidad coleccion) {
        super(provinciaEntidad, cantidad);
        this.coleccion = coleccion;
    }

    public ColeccionEntidad getColeccion() {
        return coleccion;
    }

    public void setColeccion(ColeccionEntidad coleccionEntidad) {
        this.coleccion = coleccionEntidad;
    }
}
