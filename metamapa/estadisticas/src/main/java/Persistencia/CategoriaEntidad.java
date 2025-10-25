package Persistencia;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Categoria")
public class CategoriaEntidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false, unique = true)
    private String nombre;
    @OneToMany(mappedBy = "categoria")
    private List<EstadisticaProvinciaEntidadCategoria> estadisticasProvincias;
    @OneToMany
    @JoinColumn(name = "categoria_id")
    private List<EstadisticaHoraEntidad> estadisticaHoraEntidads;
    @OneToOne
    private ProvinciaEntidad provinciaMasReportada;
    private int horaMasReportada;


    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public CategoriaEntidad() {

    }

    public CategoriaEntidad(String nombre, ProvinciaEntidad provinciaMasReportada, int horaMasReportada) {
        this.nombre = nombre;
        this.provinciaMasReportada = provinciaMasReportada;
        this.horaMasReportada = horaMasReportada;
    }

    public CategoriaEntidad(String nombre, List<EstadisticaProvinciaEntidadCategoria> estadisticasProvincias, List<EstadisticaHoraEntidad> estadisticaHoraEntidads) {
        this.nombre = nombre;
        this.estadisticasProvincias = estadisticasProvincias;
        this.estadisticaHoraEntidads = estadisticaHoraEntidads;
    }



    public String getNombre() {
        return nombre;
    }

    public List<EstadisticaProvinciaEntidadCategoria> getEstadisticasProvincias() {
        return estadisticasProvincias;
    }

    public List<EstadisticaHoraEntidad> getEstadisticaHoras() {
        return estadisticaHoraEntidads;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEstadisticasProvincias(List<EstadisticaProvinciaEntidadCategoria> estadisticasProvincias) {
        this.estadisticasProvincias = estadisticasProvincias;
    }

    public void setEstadisticaHoras(List<EstadisticaHoraEntidad> estadisticaHoraEntidads) {
        this.estadisticaHoraEntidads = estadisticaHoraEntidads;
    }

    public void addEstadisticaProvincia(EstadisticaProvinciaEntidadCategoria estadistica){
        estadisticasProvincias.add(estadistica);
    }

    public void addEstadisticaHora(EstadisticaHoraEntidad estadistica){
        estadisticaHoraEntidads.add(estadistica);
    }

    public ProvinciaEntidad getProvinciaMasReportada() {
        return provinciaMasReportada;
    }

    public void setProvinciaMasReportada(ProvinciaEntidad provinciaMasReportada) {
        this.provinciaMasReportada = provinciaMasReportada;
    }

    public int getHoraMasReportada() {
        return horaMasReportada;
    }

    public void setHoraMasReportada(int horaMasReportada) {
        this.horaMasReportada = horaMasReportada;
    }

    /* ----------------- */
}