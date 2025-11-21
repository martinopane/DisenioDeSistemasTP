package Modelo;

import Persistencia.Repositorios.RepositorioColecciones;
import Persistencia.Repositorios.RepositorioEstadisticaProvinciaColeccion;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "estadisticaProvinciaColeccion")
public class EstadisticaProvinciaColeccion extends EstadisticaProvincia {

    @ManyToOne
    @JoinColumn(name = "coleccion_id")
    private Coleccion coleccion;

    public void persistirse(){
        super.persistirse();
        RepositorioEstadisticaProvinciaColeccion.get().insert(this);
    }

    public Coleccion getColeccion() {
        return coleccion;
    }

    public void setColeccion(Coleccion coleccion) {
        this.coleccion = coleccion;
    }

    public EstadisticaProvinciaColeccion(Provincia provincia, int cantidad) {
        super(provincia, cantidad);
    }

    public EstadisticaProvinciaColeccion() {

    }
}
