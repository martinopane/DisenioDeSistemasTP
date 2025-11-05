package Modelo;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;

@Entity
public class EstadisticasGenerales extends Estadistica {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    @OneToOne
    private Categoria categoriaMasReportada;
    private int cantidadSpam;

    public void calcularEstadistica(Hecho hecho){
        if(hecho.getEsSpam()){
            cantidadSpam++;
        }
    }

    public void calcularEstadisticaCategoria(ArrayList<Categoria> categorias) {
        int maximoActual = 0;
        Categoria categoriaMaxima = null;

        for (Categoria categoria : categorias) {
            int cantidad = categoria.hechosTotales();
            if(cantidad >= maximoActual){
                maximoActual = cantidad;
                categoriaMaxima = categoria;
            }
        }

        setCategoriaMasReportada(categoriaMaxima);
    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticasGenerales() {
    }

    public EstadisticasGenerales(Categoria categoriaMasReportada, int cantidadSpam) {
        super();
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
