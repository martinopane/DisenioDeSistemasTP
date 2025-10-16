package Modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Categoria {
    private String nombre;
    private List<EstadisticaProvincia> estadisticasProvincias;
    private List<EstadisticaHora> estadisticaHoras;

    public int hechosTotales(){
        int cantidad = 0;

        for (EstadisticaHora e : estadisticaHoras) {
            cantidad += e.getCantidad();
        }

        return cantidad;
    }

    public void calcularEstadisticas(Hecho hecho){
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

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public Categoria(String nombre) {
        this.nombre = nombre;
        estadisticasProvincias = new ArrayList<>();
        estadisticaHoras = new ArrayList<>();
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

    /* ----------------- */
}
