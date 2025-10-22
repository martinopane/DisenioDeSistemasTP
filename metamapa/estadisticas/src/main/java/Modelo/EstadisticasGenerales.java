package Modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;

import java.util.Date;
import java.util.HashSet;

@Entity
public class EstadisticasGenerales extends Estadistica {
    @OneToOne
    private Categoria categoriaMasReportada;
    private int cantidadSpam;

    public void calcularEstadisticaCategoria(HashSet<Categoria> categorias) {

    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticasGenerales() {
    }

    public EstadisticasGenerales(Date fecha, Categoria categoriaMasReportada, int cantidadSpam) {
        super(fecha);
        this.categoriaMasReportada = categoriaMasReportada;
        this.cantidadSpam = cantidadSpam;
    }

    public Categoria getCategoriaMasReportada() {
        return categoriaMasReportada;
    }

    public void setCategoriaMasReportada(Categoria categoriaMasReportada) {
        this.categoriaMasReportada = categoriaMasReportada;
    }

    public int getCantidadSpam() {
        return cantidadSpam;
    }

    public void setCantidadSpam(int cantidadSpam) {
        this.cantidadSpam = cantidadSpam;
    }
}
