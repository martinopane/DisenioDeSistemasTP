package Modelo;

import Persistencia.Repositorios.RepositorioCategorias;
import Persistencia.Repositorios.RepositorioEstadisticaHora;
import jakarta.persistence.*;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


@Entity
public abstract class EstadisticaHora extends Estadistica {
    @Column(name = "hora")
    private int hora;
    @Column(name = "cantidad")
    private int cantidad;

    public void calcularEstadistica(Hecho hecho) {
        if(hecho.obtenerHora() == hora && getReporte() == null){
            cantidad++;
        }
    }

    public void persistirse(){
        RepositorioEstadisticaHora.get().insert(this);
    }

    public Map<String, Object> toMap() {
        Map<String, Object> map = super.toMap();

        map.put("hora", hora);
        map.put("cantidad", cantidad);

        return map;
    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticaHora() {}

    public EstadisticaHora(int hora, int cantidad) {
        super();
        this.hora = hora;
        this.cantidad = cantidad;
    }

    public EstadisticaHora(Date fecha) {
        this.hora = 0;
        this.cantidad = 0;
    }

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
