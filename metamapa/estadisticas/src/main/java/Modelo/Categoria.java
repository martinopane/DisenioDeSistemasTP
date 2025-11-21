package Modelo;

import Persistencia.Repositorios.RepositorioGeneracion;
import jakarta.persistence.*;

import java.util.*;
import java.util.stream.Collectors;

@Entity
@Table(name = "categoria")
public class Categoria {
    @Id
    @GeneratedValue
    private long id;
    @Column(name = "nombre", unique = true)
    private String nombre;
    @OneToMany(mappedBy = "categoria")
    private List<EstadisticaProvinciaCategoria> estadisticasProvincias;
    @OneToMany(mappedBy = "categoria")
    private List<EstadisticaHoraCategoria> estadisticaHoras = new ArrayList<>();
    @Column(name = "cantidadHechosTotales")
    private int hechosTotales;

    public int hechosTotales(){
        int cantidad = 0;

        for (EstadisticaHora e : estadisticaHoras) {
            cantidad += e.getCantidad();
        }

        return cantidad;
    }

    public void calcularEstadisticas(Hecho hecho){
        if(estadisticasProvincias.stream().noneMatch(e -> e.getProvincia().getNombre().equals(hecho.getProvincia().getNombre()) && e.getReporte() == null)){
            EstadisticaProvinciaCategoria nuevaEstadistica = new EstadisticaProvinciaCategoria(hecho.getProvincia(), 0);
            agregarEstadisticaProvincia(nuevaEstadistica);
        }

        if(estadisticaHoras.stream().noneMatch(e -> e.getHora() == hecho.obtenerHora() && e.getReporte() == null)){
            EstadisticaHoraCategoria estadistica = new EstadisticaHoraCategoria(hecho.obtenerHora(), 0);
            agregarEstadisticaHora(estadistica);
        }

        for(EstadisticaHora e : estadisticaHoras){
            e.calcularEstadistica(hecho);
        }

        for (EstadisticaProvinciaCategoria e : estadisticasProvincias) {
            e.calcularEstadistica(hecho);
        }

        hechosTotales++;
    }

    public void agregarEstadisticaHora(EstadisticaHoraCategoria e) {
        e.setCategoria(this);
        estadisticaHoras.add(e);
    }

    public void agregarEstadisticaProvincia(EstadisticaProvinciaCategoria e) {
        e.setCategoria(this);
        estadisticasProvincias.add(e);
    }

    public List<Estadistica> getEstadisticas() {
        ArrayList<Estadistica> estadisticas = new ArrayList<>();
        estadisticas.addAll(estadisticaHoras.stream().filter(e -> e.getReporte() == null).toList());
        estadisticas.addAll(estadisticasProvincias.stream().filter(e -> e.getReporte() == null).toList());
        return estadisticas;
    }

    public Map<String, Object> toMap(){
        HashMap<String ,Object> categoria = new HashMap<>();

        categoria.put("id", id);
        categoria.put("nombre", nombre);
        categoria.put("hechosTotales", hechosTotales);
        categoria.put("estadisticasProvincias", estadisticasProvincias.stream().map(EstadisticaProvinciaCategoria::toMap).toList());
        categoria.put("estadisticasHoras", estadisticaHoras.stream().map(EstadisticaHoraCategoria::toMap).toList());

        return categoria;
    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public Categoria() {

    }

    public Categoria(String nombre) {
        this.nombre = nombre;
        estadisticasProvincias = new ArrayList<>();
        estadisticaHoras = new ArrayList<>(); //estadisticaHorasInicializada();
    }

    public Categoria(String nombre, List<EstadisticaProvinciaCategoria> estadisticasProvincias, List<EstadisticaHoraCategoria> estadisticaHoras) {
        this.nombre = nombre;
        this.estadisticasProvincias = estadisticasProvincias;
        this.estadisticaHoras = estadisticaHoras;
    }

    public String getNombre() {
        return nombre;
    }

    public List<EstadisticaProvinciaCategoria> getEstadisticasProvincias() {
        return estadisticasProvincias;
    }

    public List<EstadisticaHoraCategoria> getEstadisticaHoras() {
        return estadisticaHoras;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEstadisticasProvincias(List<EstadisticaProvinciaCategoria> estadisticasProvincias) {
        this.estadisticasProvincias = estadisticasProvincias;
    }

    public void setEstadisticaHoras(List<EstadisticaHoraCategoria> estadisticaHoras) {
        this.estadisticaHoras = estadisticaHoras;
    }

    public void addEstadisticaProvincia(EstadisticaProvinciaCategoria estadistica){
        estadistica.setCategoria(this);
        estadisticasProvincias.add(estadistica);
    }

    public void addEstadisticaHora(EstadisticaHoraCategoria estadistica){
        estadistica.setCategoria(this);
        estadisticaHoras.add(estadistica);
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getHechosTotales() {
        return hechosTotales;
    }

    public void setHechosTotales(int hechosTotales) {
        this.hechosTotales = hechosTotales;
    }


    /* ----------------- */
}

