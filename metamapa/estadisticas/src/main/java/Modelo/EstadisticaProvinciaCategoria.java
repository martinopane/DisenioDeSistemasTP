package Modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.util.Date;

@Entity
public class EstadisticaProvinciaCategoria extends EstadisticaProvincia{

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public EstadisticaProvinciaCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public EstadisticaProvinciaCategoria(Provincia provincia, int cantidad, Categoria categoria) {
        super(provincia, cantidad);
        this.categoria = categoria;
    }

    public EstadisticaProvinciaCategoria() {

    }
}
