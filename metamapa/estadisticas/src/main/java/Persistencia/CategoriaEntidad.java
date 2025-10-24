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
    private String nombre;
    @OneToMany(mappedBy = "categoria")
    private List<EstadisticaProvinciaEntidadCategoria> estadisticasProvincias;
    @OneToMany
    @JoinColumn(name = "categoria_id")
    private List<EstadisticaHoraEntidad> estadisticaHoraEntidads;


    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public CategoriaEntidad() {

    }

    public CategoriaEntidad(String nombre) {
        this.nombre = nombre;
        estadisticasProvincias = new ArrayList<>();
        estadisticaHoraEntidads = estadisticaHorasInicializada();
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

    public ProvinciaEntidad provinciaMasReportada() {
        return null;
    }

    public ArrayList<EstadisticaHoraEntidad> estadisticaHorasInicializada(){
        ArrayList<EstadisticaHoraEntidad> estadisticaHorasInicializadaEntidad = new ArrayList<>();

        for(int i = 0; i < 24; i++){
            EstadisticaHoraEntidad estadistica = new EstadisticaHoraEntidad(i, 0);
            estadisticaHorasInicializadaEntidad.add(estadistica);
        }

        return estadisticaHorasInicializadaEntidad;
    }

    /* ----------------- */
}