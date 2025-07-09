package modelo.Colecciones;

import modelo.Criterios.CriterioDePertenencia;

import java.util.ArrayList;
import java.util.List;

public class Filtrador {
    private static Filtrador instancia;

    private Filtrador(){

    }

    public List<Hecho> filtrarHechos(List<Hecho> hechos, List<CriterioDePertenencia> criterios) {

        ArrayList<Hecho> hechosFiltrados = new ArrayList<>();

        for(Hecho h : hechos) {
            for(CriterioDePertenencia c : criterios) {
                if(c.cumpleCriterio(h)){
                    hechosFiltrados.add(h);
                    break;
                }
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
