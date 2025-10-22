package Modelo;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Entity
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nombre;
    @OneToMany
    @JoinColumn(name = "categoria_id")
    private List<EstadisticaProvincia> estadisticasProvincias;
    @OneToMany
    @JoinColumn(name = "categoria_id")
    private List<EstadisticaHora> estadisticaHoras;

    public int hechosTotales(){
        int cantidad = 0;

        for (EstadisticaHora e : estadisticaHoras) {
            cantidad += e.getCantidad();
        }

        return cantidad;
    }

    public void calcularEstadisticas(Hecho hecho){
        if(estadisticasProvincias.stream().noneMatch(e -> e.getProvincia().getNombre().equals(hecho.getProvincia()))){
            EstadisticaProvincia nuevaEstadistica = new EstadisticaProvincia(Calendar.getInstance().getTime(), new Provincia(hecho.getProvincia()), 0);
        }

        for(EstadisticaHora e : estadisticaHoras){
            e.calcularEstadistica(hecho);
        }

        for (EstadisticaProvincia e : estadisticasProvincias) {
            e.calcularEstadistica(hecho);
        }
    }

    public boolean mismaCategoria(Categoria categoria){
        return categoria.getNombre().equals(this.nombre);
    }

    public int horaMasFrecuente() {
        return estadisticaHoras.stream()
                .max(java.util.Comparator.comparingInt(EstadisticaHora::getCantidad))
                .map(EstadisticaHora::getHora)
                .orElse(-1); // Devuelve -1 si la lista de estadísticas está vacía
    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public Categoria() {

    }

    public Categoria(String nombre) {
        this.nombre = nombre;
        estadisticasProvincias = new ArrayList<>();
        estadisticaHoras = estadisticaHorasInicializada();
    }

    public Categoria(String nombre, List<EstadisticaProvincia> estadisticasProvincias, List<EstadisticaHora> estadisticaHoras) {
        this.nombre = nombre;
        this.estadisticasProvincias = estadisticasProvincias;
        this.estadisticaHoras = estadisticaHoras;
    }

    public String getNombre() {
        return nombre;
    }

    public List<EstadisticaProvincia> getEstadisticasProvincias() {
        return estadisticasProvincias;
    }

    public List<EstadisticaHora> getEstadisticaHoras() {
        return estadisticaHoras;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEstadisticasProvincias(List<EstadisticaProvincia> estadisticasProvincias) {
        this.estadisticasProvincias = estadisticasProvincias;
    }

    public void setEstadisticaHoras(List<EstadisticaHora> estadisticaHoras) {
        this.estadisticaHoras = estadisticaHoras;
    }

    public void addEstadisticaProvincia(EstadisticaProvincia estadistica){
        estadisticasProvincias.add(estadistica);
    }

    public void addEstadisticaHora(EstadisticaHora estadistica){
        estadisticaHoras.add(estadistica);
    }

    public Provincia provinciaMasReportada() {
        return null;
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

