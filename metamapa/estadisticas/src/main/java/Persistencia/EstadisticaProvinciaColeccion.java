package Persistencia;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class EstadisticaProvinciaColeccion extends EstadisticaProvincia{
    @ManyToOne
    @JoinColumn(name = "coleccion_id")
    private Coleccion coleccion;

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticaProvinciaColeccion() {
    }

    public Coleccion getColeccion() {
        return coleccion;
    }

    public void setColeccion(Coleccion coleccion) {
        this.coleccion = coleccion;
    }
}
