package modelo.Fuentes;

import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class Conexion {
    public Map<String,Object> siguienteHecho(URL url, Date fechaUltimaConsulta){
        Map<String,Object> map = new HashMap<>();
        return null;
    }
}

/*
Map<String, Object> nuevoHecho = siguienteHecho("...", "4/5/2025");
String titulo = nuevoHecho.get("titulo");
String descripcion = nuevoHecho.get("descripcion");
...
Hecho hecho = new Hecho(titulo, descripcion, ...);
 */
