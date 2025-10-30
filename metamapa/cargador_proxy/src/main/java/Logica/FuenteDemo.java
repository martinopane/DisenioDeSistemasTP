package Logica;

import Modelo.ContenidoMultimedia;
import Modelo.Hecho;
import Modelo.Persona;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class FuenteDemo implements TipoIntegracion {
    Conexion conexion;

    public ArrayList<Hecho> importarHechos (String link){
        Map<String, Object> hechoDesnormalizado;
        ArrayList<Hecho> hechos = new ArrayList<>();
        hechoDesnormalizado = conexion.siguienteHecho(link, null);
        while(hechoDesnormalizado != null){
            Hecho hecho = convertirHecho(hechoDesnormalizado);
            hechos.add(hecho);
            hechoDesnormalizado = conexion.siguienteHecho(link, null);
        }
        return hechos;
    }

    public Hecho convertirHecho(Map<String, Object> h){
        String titulo = (String) h.get("titulo");
        String descripcion = (String) h.get("descripcion");
        String categoria = (String) h.get("categoria");
        int longitud = (Integer) h.get("longitud");
        int latitud = (Integer) h.get("latitud");
        LocalDate fechaHecho = (LocalDate) h.get("fechaHecho");
        LocalDate fechaCarga = (LocalDate) h.get("fechaCarga");
        ArrayList<ContenidoMultimedia> multimedias = (ArrayList<ContenidoMultimedia>) h.get("multimedia");
        Persona contribuyente = (Persona) h.get("persona");
        Boolean anonimo = (Boolean) h.get("anonimo");

        return new Hecho(titulo,descripcion,categoria,longitud,latitud,fechaHecho,fechaCarga,multimedias,contribuyente,anonimo);
    }

    /* ---- CONSTRUCTORES, GETTERS Y SETTERS ---- */

    public FuenteDemo() {
        this.conexion = new Conexion();
    }

    /* ------------------------------------------ */
}
