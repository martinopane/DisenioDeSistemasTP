package Modelo;

import Persistencia.Repositorios.RepositorioEstadisticaHora;
import jakarta.persistence.*;

@Entity
@Table(name = "estadisticaHoraCategoria")
public class EstadisticaHoraCategoria extends EstadisticaHora{
    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    public void persistirse(EntityManager em) {
        em.persist(this);
    }


    public EstadisticaHoraCategoria(int hora, int cantidad) {
        super(hora, cantidad);
    }

    public EstadisticaHoraCategoria() {

    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
