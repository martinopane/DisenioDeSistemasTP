package Modelo;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Coleccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String handle;
    @OneToMany
    @JoinColumn(name = "coleccion_id")
    private List<EstadisticaProvincia> estadisticaProvincias;

    public String provinciaMasReportada(){
        Provincia provinciaMasReportada = new Provincia("");
        int cantidadMasReportada = 0;

        for (EstadisticaProvincia e : estadisticaProvincias) {
            if(e.getCantidad() >= cantidadMasReportada){
                cantidadMasReportada = e.getCantidad();
                provinciaMasReportada = e.getProvincia();
            }
        }
        return provinciaMasReportada.getNombre();
    }

    public void calcularEstadistica(Hecho hecho){
        for(EstadisticaProvincia e : estadisticaProvincias){
            e.calcularEstadistica(hecho);
        }
    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public Coleccion() {

    }

    public Coleccion(String handle) {
        this.handle = handle;
        estadisticaProvincias = new ArrayList<>();
    }

    public Coleccion(String handle, List<EstadisticaProvincia> estadisticaProvincias) {
        this.handle = handle;
        this.estadisticaProvincias = estadisticaProvincias;
    }

    public String getHandle() {
        return handle;
    }

    public List<EstadisticaProvincia> getEstadisticaProvincias() {
        return estadisticaProvincias;
    }

    public void setHandle(String handle) {
        this.handle = handle;
    }

    public void setEstadisticaProvincias(List<EstadisticaProvincia> estadisticaProvincias) {
        this.estadisticaProvincias = estadisticaProvincias;
    }

    public void addEstadisticaProvincia(EstadisticaProvincia provincia) {
        estadisticaProvincias.add(provincia);
    }
}
