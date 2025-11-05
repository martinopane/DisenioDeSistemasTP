package Modelo;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Coleccion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(unique = true)
    private String handle;
    @OneToMany(mappedBy = "coleccion")
    private List<EstadisticaProvinciaColeccion> estadisticaProvincias;
    @ManyToOne
    private Provincia provinciaMasReportada;

    public Provincia provinciaMasReportada(){
        return estadisticaProvincias.stream()
                .max(java.util.Comparator.comparingInt(EstadisticaProvincia::getCantidad))
                .map(EstadisticaProvincia::getProvincia)
                .orElse(null);
    }

    public void calcularEstadistica(Hecho hecho){
        if(estadisticaProvincias.stream().noneMatch(e -> e.getProvincia().getNombre().equals(hecho.getProvincia()))){
            EstadisticaProvinciaColeccion nuevaEstadistica = new EstadisticaProvinciaColeccion(new Provincia(hecho.getProvincia()), 0, this);
            estadisticaProvincias.add(nuevaEstadistica);
        }

        for (EstadisticaProvinciaColeccion e : estadisticaProvincias) {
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

    public Coleccion(String handle, List<EstadisticaProvinciaColeccion> estadisticaProvincias) {
        this.handle = handle;
        this.estadisticaProvincias = estadisticaProvincias;
    }

    public String getHandle() {
        return handle;
    }

    public List<EstadisticaProvinciaColeccion> getEstadisticaProvincias() {
        return estadisticaProvincias;
    }

    public void setHandle(String handle) {
        this.handle = handle;
    }

    public void setEstadisticaProvincias(List<EstadisticaProvinciaColeccion> estadisticaProvincias) {
        this.estadisticaProvincias = estadisticaProvincias;
    }

    public void addEstadisticaProvincia(EstadisticaProvinciaColeccion provincia) {
        estadisticaProvincias.add(provincia);
    }

    public Provincia getProvinciaMasReportada() {
        return provinciaMasReportada;
    }

    public void setProvinciaMasReportada(Provincia provinciaMasReportada) {
        this.provinciaMasReportada = provinciaMasReportada;
    }
}
