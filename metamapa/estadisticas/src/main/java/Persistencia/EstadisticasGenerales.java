package Persistencia;

import Modelo.Categoria;
import Modelo.Estadistica;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;

import java.util.Date;
import java.util.HashSet;

@Entity
public class EstadisticasGenerales extends Estadistica {
    @OneToOne
    private Modelo.Categoria categoriaMasReportada;
    private int cantidadSpam;

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticasGenerales() {
    }

    public EstadisticasGenerales(Date fecha, Modelo.Categoria categoriaMasReportada, int cantidadSpam) {
        super(fecha);
        this.categoriaMasReportada = categoriaMasReportada;
        this.cantidadSpam = cantidadSpam;
    }

    public Modelo.Categoria getCategoriaMasReportada() {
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
