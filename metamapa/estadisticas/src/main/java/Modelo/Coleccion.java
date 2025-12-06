package Modelo;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "coleccion")
public class Coleccion {
    @Id
    @GeneratedValue
    private long id;
    @Column(name = "handle", unique = true)
    private String handle;
    @Column(name = "nombre")
    private String nombre;
    @OneToMany(mappedBy = "coleccion")
    private List<EstadisticaProvinciaColeccion> estadisticasProvincias;

    public Provincia provinciaMasReportada(){
        return estadisticasProvincias.stream()
                .max(java.util.Comparator.comparingInt(EstadisticaProvincia::getCantidad))
                .map(EstadisticaProvincia::getProvincia)
                .orElse(null);
    }

    public void calcularEstadistica(Hecho hecho){
        if(estadisticasProvincias.stream().noneMatch(e -> e.getProvincia().getNombre().equals(hecho.getProvincia().getNombre()) && e.getReporte() == null)){
            EstadisticaProvinciaColeccion nuevaEstadistica = new EstadisticaProvinciaColeccion(hecho.getProvincia(), 0);
            agregarEstadisticaProvincia(nuevaEstadistica);
        }

        for (EstadisticaProvinciaColeccion e : estadisticasProvincias) {
            e.calcularEstadistica(hecho);
        }
    }

    public void agregarEstadisticaProvincia(EstadisticaProvinciaColeccion e) {
        e.setColeccion(this);
        estadisticasProvincias.add(e);
    }

    public List<Estadistica> getEstadisticas(){
        List<Estadistica> estadisticas = new ArrayList<>();
        estadisticas.addAll(estadisticasProvincias.stream().filter(e -> e.getReporte() == null).toList());
        return estadisticas;
    }

    public Map<String, Object> toMap(){
        Map<String, Object> map = new HashMap<>();

        map.put("handle", handle);
        map.put("nombre", nombre);
        map.put("estadisticasProvincias", estadisticasProvincias.stream().map(EstadisticaProvinciaColeccion::toMap).toList());

        return map;
    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */



    public Coleccion() {

    }

    public Coleccion(String nombre, String handle) {
        this.handle = handle;
        this.nombre = nombre;
        estadisticasProvincias = new ArrayList<>();
    }

    public Coleccion(String nombre, List<EstadisticaProvinciaColeccion> estadisticaProvincias) {
        this.nombre = nombre;
        this.estadisticasProvincias = estadisticaProvincias;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getHandle() {
        return handle;
    }

    public void setHandle(String handle) {
        this.handle = handle;
    }

    public String getNombre() {
        return nombre;
    }

    public List<EstadisticaProvinciaColeccion> getEstadisticaProvincias() {
        return estadisticasProvincias;
    }

    public void setNombre(String handle) {
        this.nombre = handle;
    }

    public void setEstadisticaProvincias(List<EstadisticaProvinciaColeccion> estadisticaProvincias) {
        this.estadisticasProvincias = estadisticaProvincias;
    }

    public void addEstadisticaProvincia(EstadisticaProvinciaColeccion provincia) {
        estadisticasProvincias.add(provincia);
    }
}
