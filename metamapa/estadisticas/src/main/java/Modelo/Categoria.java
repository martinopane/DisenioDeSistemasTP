package Modelo;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

@Entity
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(unique = true)
    private String nombre;
    @OneToMany(mappedBy = "categoria")
    private List<EstadisticaProvinciaCategoria> estadisticasProvincias;
    @OneToMany(mappedBy = "categoria")
    private List<EstadisticaHora> estadisticaHoras;
    @ManyToOne
    private Provincia provinciaMasReportada;
    private int horaMasReportada;

    public int hechosTotales(){
        int cantidad = 0;

        for (EstadisticaHora e : estadisticaHoras) {
            cantidad += e.getCantidad();
        }

        return cantidad;
    }

    public void calcularEstadisticas(Hecho hecho){
        System.out.println("Calculando estadisticas de categoria " + nombre + ".");
        if(estadisticasProvincias.stream().noneMatch(e -> e.getProvincia().getNombre().equals(hecho.getProvincia()))){
            EstadisticaProvinciaCategoria nuevaEstadistica = new EstadisticaProvinciaCategoria(new Provincia(hecho.getProvincia()), 0, this);
            estadisticasProvincias.add(nuevaEstadistica);
        }

        for(EstadisticaHora e : estadisticaHoras){
            e.calcularEstadistica(hecho);
        }

        for (EstadisticaProvinciaCategoria e : estadisticasProvincias) {
            e.calcularEstadistica(hecho);
        }
    }

    public int horaMasFrecuente() {
        return estadisticaHoras.stream()
                .max(java.util.Comparator.comparingInt(EstadisticaHora::getCantidad))
                .map(EstadisticaHora::getHora)
                .orElse(-1); // Devuelve -1 si la lista de estadísticas está vacía
    }

    public Provincia provinciaMasReportada() {
        return estadisticasProvincias.stream()
                .max(java.util.Comparator.comparingInt(EstadisticaProvincia::getCantidad))
                .map(EstadisticaProvincia::getProvincia)
                .orElse(null);
    }

    public void setMaximosActuales(){
        horaMasReportada = horaMasFrecuente();
        provinciaMasReportada = provinciaMasReportada();
    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public Categoria() {

    }

    public Categoria(String nombre) {
        this.nombre = nombre;
        estadisticasProvincias = new ArrayList<>();
        estadisticaHoras = estadisticaHorasInicializada();
    }

    public Categoria(String nombre, List<EstadisticaProvinciaCategoria> estadisticasProvincias, List<EstadisticaHora> estadisticaHoras) {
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

    public List<EstadisticaHora> getEstadisticaHoras() {
        return estadisticaHoras;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEstadisticasProvincias(List<EstadisticaProvinciaCategoria> estadisticasProvincias) {
        this.estadisticasProvincias = estadisticasProvincias;
    }

    public void setEstadisticaHoras(List<EstadisticaHora> estadisticaHoras) {
        this.estadisticaHoras = estadisticaHoras;
    }

    public void addEstadisticaProvincia(EstadisticaProvinciaCategoria estadistica){
        estadisticasProvincias.add(estadistica);
    }

    public void addEstadisticaHora(EstadisticaHora estadistica){
        estadisticaHoras.add(estadistica);
    }

    public Provincia getProvinciaMasReportada() {
        return provinciaMasReportada;
    }

    public void setProvinciaMasReportada(Provincia provinciaMasReportada) {
        this.provinciaMasReportada = provinciaMasReportada;
    }

    public int getHoraMasReportada() {
        return horaMasReportada;
    }

    public void setHoraMasReportada(int horaMasReportada) {
        this.horaMasReportada = horaMasReportada;
    }

    public ArrayList<EstadisticaHora> estadisticaHorasInicializada(){
        ArrayList<EstadisticaHora> estadisticaHorasInicializada = new ArrayList<>();

        for(int i = 0; i < 24; i++){
            EstadisticaHora estadistica = new EstadisticaHora(i, 0);
            estadisticaHorasInicializada.add(estadistica);
        }

        return estadisticaHorasInicializada;
    }

    /* ----------------- */
}

