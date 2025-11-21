package Modelo;

import Persistencia.Repositorios.RepositorioProvincias;
import jakarta.persistence.*;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Entity
public abstract class EstadisticaProvincia extends Estadistica {
    @ManyToOne
    @JoinColumn(name = "provincia_id")
    private Provincia provincia;
    @Column(name = "cantidad")
    private int cantidad;

    public void persistirse(){
        provincia = RepositorioProvincias.get().saveOrGetProvincia(provincia);
    }

    public void calcularEstadistica(Hecho hecho) {
        if(hecho.getProvincia().getNombre().equals(provincia.getNombre()) && getReporte() == null){
            cantidad++;
        }
    }

    public Map<String, Object> toMap(){
        Map<String, Object> map = super.toMap();

        map.put("cantidad", cantidad);
        map.put("provincia", provincia.getNombre());

        return map;
    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticaProvincia() {

    }

    public EstadisticaProvincia(Provincia provincia, int cantidad) {
        super();
        this.provincia = provincia;
        this.cantidad = cantidad;
    }

    public Provincia getProvincia() {
        return provincia;
    }

    public void setProvincia(Provincia provincia) {
        this.provincia = provincia;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
