package presentacion.dtos;

import java.util.HashMap;
import java.util.Map;

public class CategoriasDTO {
    private int idCategoria;
    private String nombre;
    private int hechosTotales;

    public CategoriasDTO(String nombre, int idCategoria, int hechosTotales) {
        this.idCategoria = idCategoria;
        this.nombre = nombre;
        this.hechosTotales = hechosTotales;
    }

    public Map<String, Object> toMap(){
        HashMap<String, Object> map = new HashMap<>();

        map.put("idCategoria", idCategoria);
        map.put("nombre", nombre);
        map.put("hechosTotales", hechosTotales);

        return map;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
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

