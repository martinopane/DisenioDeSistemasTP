package Persistencia;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "EstadisticaProvinciaColeccion")
public class EstadisticaProvinciaEntidadColeccion extends EstadisticaProvinciaEntidad {
    @ManyToOne
    @JoinColumn(name = "coleccion_id")
    private ColeccionEntidad coleccion;

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticaProvinciaEntidadColeccion() {
    }

    public ColeccionEntidad getColeccion() {
        return coleccion;
    }

    public void setColeccion(ColeccionEntidad coleccionEntidad) {
        this.coleccion = coleccionEntidad;
    }
}
