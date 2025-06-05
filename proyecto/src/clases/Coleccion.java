package clases;

import java.util.ArrayList;
import java.util.List;

public class Coleccion {


    private String identificador;
    private Handle handle;
    private String titulo;
    private String descripcion;
    private Usuario creador;
    private Fuente fuente;
    private List<Hecho> hechos;
    private List<CriterioDePertenencia> criteriosDePertenencia;


    public List <Hecho> obtenerHechos() {
        //return new ArrayList<>(hechos);
        return new ArrayList<>();

    }

    public List<Hecho> filtrarHechos(List<CriterioDePertenencia> criterios) {
        //return new ArrayList<>(hechos);
        return new ArrayList<>();

    }

}
