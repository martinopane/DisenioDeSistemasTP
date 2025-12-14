package Modelo;

import Persistencia.Repositorios.RepositorioCategorias;
import Persistencia.Repositorios.RepositorioEstadisticaProvinciaCategoria;
import Persistencia.Repositorios.RepositorioProvincias;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "estadisticaProvinciaCategoria")
public class EstadisticaProvinciaCategoria extends EstadisticaProvincia{

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    public void persistirse(EntityManager em){
        setProvincia(RepositorioProvincias.get().saveOrGetProvincia(em, getProvincia()));

        // Asegurar que categoria es managed
        if (this.getCategoria() != null && !em.contains(this.getCategoria())) {
            this.setCategoria(em.getReference(
                    Categoria.class,
                    this.getCategoria().getId()
            ));
        }

        em.persist(this);

    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public EstadisticaProvinciaCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public EstadisticaProvinciaCategoria(Provincia provincia, int cantidad) {
        super(provincia, cantidad);
    }

    public EstadisticaProvinciaCategoria() {

    }
}
