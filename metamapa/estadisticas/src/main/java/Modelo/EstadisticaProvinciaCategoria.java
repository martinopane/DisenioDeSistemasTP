package Modelo;

import Persistencia.Repositorios.RepositorioCategorias;
import Persistencia.Repositorios.RepositorioEstadisticaProvinciaCategoria;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "estadisticaProvinciaCategoria")
public class EstadisticaProvinciaCategoria extends EstadisticaProvincia{

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    public void persistirse(){
        super.persistirse();
        RepositorioEstadisticaProvinciaCategoria.get().insert(this);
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
