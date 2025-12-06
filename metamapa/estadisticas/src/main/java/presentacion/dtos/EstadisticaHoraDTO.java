package presentacion.dtos;

import Modelo.EstadisticaHora;
import Modelo.EstadisticaProvincia;

import java.util.HashMap;
import java.util.Map;

public class EstadisticaHoraDTO {
    private int hora;
    private int cantidad;

    public static EstadisticaHoraDTO from(EstadisticaHora e){
        return new EstadisticaHoraDTO(e.getHora(), e.getCantidad());
    }

    public Map<String, Object> toMap(){
        Map<String, Object> map = new HashMap<>();
        map.put("hora", hora);
        map.put("cantidad", cantidad);
        return map;
    }

    public EstadisticaHoraDTO(int hora, int cantidad) {
        this.hora = hora;
        this.cantidad = cantidad;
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

