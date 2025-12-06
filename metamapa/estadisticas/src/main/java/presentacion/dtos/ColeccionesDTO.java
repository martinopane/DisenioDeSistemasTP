package presentacion.dtos;

import java.util.HashMap;
import java.util.Map;

public class ColeccionesDTO {
    private int id;
    private String nombre;
    private String handle;

    public Map<String, Object> toMap(){
        HashMap<String, Object> map = new HashMap<>();

        map.put("id", id);
        map.put("nombre", nombre);
        map.put("handle", handle);

        return map;
    }

    public ColeccionesDTO(int id, String nombre, String handle) {
        this.id = id;
        this.nombre = nombre;
        this.handle = handle;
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

    public String getHandle() {
        return handle;
    }

    public void setHandle(String handle) {
        this.handle = handle;
    }
}
