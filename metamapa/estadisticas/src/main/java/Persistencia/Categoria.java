package Persistencia;

import Modelo.Hecho;
import Modelo.Provincia;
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
    @OneToMany(mappedBy = "categoria")
    private List<EstadisticaProvinciaCategoria> estadisticasProvincias;
    @OneToMany
    @JoinColumn(name = "categoria_id")
    private List<EstadisticaHora> estadisticaHoras;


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