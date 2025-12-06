package presentacion.dtos;

import Modelo.EstadisticaHora;
import Modelo.EstadisticaProvincia;

import java.util.HashMap;
import java.util.Map;

public class EstadisticaProvinciaDTO {
    private String provincia;
    private int cantidad;

    public static EstadisticaProvinciaDTO from(EstadisticaProvincia e){
        return new EstadisticaProvinciaDTO(e.getProvincia().getNombre(), e.getCantidad());
    }

    public Map<String, Object> toMap(){
        Map<String, Object> map = new HashMap<>();
        map.put("provincia", provincia );
        map.put("cantidad", cantidad);
        return map;
    }

    public EstadisticaProvinciaDTO(String provincia, int cantidad) {
        this.provincia = provincia;
        this.cantidad = cantidad;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
