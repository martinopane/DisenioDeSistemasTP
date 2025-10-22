package Persistencia;

import Modelo.Categoria;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class EstadisticaProvinciaCategoria extends EstadisticaProvincia {
    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticaProvinciaCategoria() {
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
