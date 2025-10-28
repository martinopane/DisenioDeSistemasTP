package Persistencia;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.util.Date;

@Entity
@Table(name = "EstadisticasGenerales")
public class EstadisticasGeneralesEntidad extends EstadisticaEntidad {
    @OneToOne
    private CategoriaEntidad categoriaMasReportada;
    private int cantidadSpam;

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticasGeneralesEntidad() {
    }

    public EstadisticasGeneralesEntidad(CategoriaEntidad categoriaMasReportada, int cantidadSpam) {
        this.categoriaMasReportada = categoriaMasReportada;
        this.cantidadSpam = cantidadSpam;
    }

    public CategoriaEntidad getCategoriaMasReportada() {
        return categoriaMasReportada;
    }

    public void setCategoriaMasReportada(CategoriaEntidad categoriaMasReportada) {
        this.categoriaMasReportada = categoriaMasReportada;
    }

    public int getCantidadSpam() {
        return cantidadSpam;
    }

    public void setCantidadSpam(int cantidadSpam) {
        this.cantidadSpam = cantidadSpam;
    }
}
