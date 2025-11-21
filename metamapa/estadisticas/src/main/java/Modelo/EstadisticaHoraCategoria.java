package Modelo;

import Persistencia.Repositorios.RepositorioEstadisticaHora;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "estadisticaHoraCategoria")
public class EstadisticaHoraCategoria extends EstadisticaHora{
    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    public EstadisticaHoraCategoria(int hora, int cantidad) {
        super(hora, cantidad);
    }

    public EstadisticaHoraCategoria() {

    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
