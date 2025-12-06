package Modelo;

import Persistencia.Repositorios.RepositorioColecciones;
import Persistencia.Repositorios.RepositorioEstadisticaProvinciaColeccion;
import Persistencia.Repositorios.RepositorioProvincias;
import jakarta.persistence.*;

@Entity
@Table(name = "estadisticaProvinciaColeccion")
public class EstadisticaProvinciaColeccion extends EstadisticaProvincia {

    @ManyToOne
    @JoinColumn(name = "coleccion_id")
    private Coleccion coleccion;

    public void persistirse(EntityManager em){
        setProvincia(RepositorioProvincias.get().saveOrGetProvincia(em, getProvincia()));

        // coleccion
        if (this.getColeccion() != null && !em.contains(this.getColeccion())) {
            this.setColeccion(em.getReference(
                    Coleccion.class,
                    this.getColeccion().getId()
            ));
        }

        em.persist(this);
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
