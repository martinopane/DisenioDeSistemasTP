package Persistencia;

import Modelo.Categoria;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.Date;

@Entity
@Table(name = "EstadisticaProvinciaCategoria")
public class EstadisticaProvinciaEntidadCategoria extends EstadisticaProvinciaEntidad {
    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private CategoriaEntidad categoria;

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticaProvinciaEntidadCategoria() {
    }

    public EstadisticaProvinciaEntidadCategoria(ProvinciaEntidad provinciaEntidad, int cantidad, CategoriaEntidad categoria) {
        super(provinciaEntidad, cantidad);
        this.categoria = categoria;
    }

    public CategoriaEntidad getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaEntidad categoria) {
        this.categoria = categoria;
    }
}
