package presentacion.dtos;

import java.util.HashMap;
import java.util.Map;

public class CategoriasDTO {
    private int id;
    private String nombre;
    private int hechosTotales;

    public Map<String, Object> toMap(){
        HashMap<String, Object> map = new HashMap<>();

        map.put("id", id);
        map.put("nombre", nombre);
        map.put("hechosTotales", hechosTotales);

        return map;
    }

    public CategoriasDTO(String nombre, int id, int hechosTotales) {
        this.id = id;
        this.nombre = nombre;
        this.hechosTotales = hechosTotales;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getHechosTotales() {
        return hechosTotales;
    }

    public void setHechosTotales(int hechosTotales) {
        this.hechosTotales = hechosTotales;
    }
}

