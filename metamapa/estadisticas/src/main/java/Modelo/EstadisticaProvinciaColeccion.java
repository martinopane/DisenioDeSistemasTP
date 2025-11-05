package Modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class EstadisticaProvinciaColeccion extends EstadisticaProvincia {

    @ManyToOne
    @JoinColumn(name = "coleccion_id")
    private Coleccion coleccion;

    public Coleccion getColeccion() {
        return coleccion;
    }

    public void setColeccion(Coleccion coleccion) {
        this.coleccion = coleccion;
    }

    public EstadisticaProvinciaColeccion(Provincia provincia, int cantidad, Coleccion coleccion) {
        super(provincia, cantidad);
        this.coleccion = coleccion;
    }

    public EstadisticaProvinciaColeccion() {

    }
}
