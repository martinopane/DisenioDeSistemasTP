package Modelo;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;


public class Categoria {
    private String nombre;
    private List<EstadisticaProvincia> estadisticasProvincias;
    private List<EstadisticaHora> estadisticaHoras;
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

