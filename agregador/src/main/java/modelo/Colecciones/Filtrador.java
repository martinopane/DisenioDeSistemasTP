package modelo.Colecciones;

import modelo.Criterios.CriterioDePertenencia;

import java.util.ArrayList;
import java.util.List;

public class Filtrador {
    private static Filtrador instancia;

    private Filtrador(){

    }

    public ArrayList<Hecho> filtrarHechos(ArrayList<Hecho> hechos, ArrayList<CriterioDePertenencia> criterios) {

        ArrayList<Hecho> hechosFiltrados = new ArrayList<>();

        for(Hecho h : hechos) {
            boolean controlador = true;
            for(CriterioDePertenencia c : criterios) {
                if(!c.cumpleCriterio(h)){
                    controlador = false;
                    break;
                }
            }
            if(controlador){
                hechosFiltrados.add(h);
            }
        }
        return hechosFiltrados;
    }

    public static Filtrador getInstancia(){
        if(instancia == null){
            instancia = new Filtrador();
        }
        return instancia;
    }
}
