package Modelo;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

public class Coleccion {
    @Column(nullable = false, unique = true)
    private String handle;
    private List<EstadisticaProvincia> estadisticaProvincias;
    private Provincia provinciaMasReportada;

    public Provincia provinciaMasReportada(){
        Provincia provinciaMasReportada = new Provincia("");
        int cantidadMasReportada = 0;

        for (EstadisticaProvincia e : estadisticaProvincias) {
            if(e.getCantidad() >= cantidadMasReportada){
                cantidadMasReportada = e.getCantidad();
                provinciaMasReportada = e.getProvincia();
            }
        }
        return provinciaMasReportada;
    }

    public void calcularEstadistica(Hecho hecho){
        for(EstadisticaProvincia e : estadisticaProvincias){
            e.calcularEstadistica(hecho);
        }
    }

    public void setMaximosActuales(){
        provinciaMasReportada = provinciaMasReportada();
    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public Coleccion() {

    }

    public Coleccion(String handle) {
        this.handle = handle;
        estadisticaProvincias = new ArrayList<>();
    }

    public Coleccion(String handle, List<EstadisticaProvincia> estadisticaProvincias) {
        this.handle = handle;
        this.estadisticaProvincias = estadisticaProvincias;
    }

    public String getHandle() {
        return handle;
    }

    public List<EstadisticaProvincia> getEstadisticaProvincias() {
        return estadisticaProvincias;
    }

    public void setHandle(String handle) {
        this.handle = handle;
    }

    public void setEstadisticaProvincias(List<EstadisticaProvincia> estadisticaProvincias) {
        this.estadisticaProvincias = estadisticaProvincias;
    }

    public void addEstadisticaProvincia(EstadisticaProvincia provincia) {
        estadisticaProvincias.add(provincia);
    }

    public Provincia getProvinciaMasReportada() {
        return provinciaMasReportada;
    }

    public void setProvinciaMasReportada(Provincia provinciaMasReportada) {
        this.provinciaMasReportada = provinciaMasReportada;
    }
}
