package clases.Colecciones;

import clases.Criterios.CriterioDePertenencia;
import clases.SolicitudEliminacion.DetectorSpam;

import java.util.ArrayList;

public class Filtrador {
    private static Filtrador instancia;

    public boolean esSpam(String texto) {
        return true;
    }

    private Filtrador() {

    }

    public static Filtrador getInstancia() {
        if(instancia == null) {
            instancia = new Filtrador();
        }
        return instancia;
    }

    public ArrayList<Hecho> filtrarHechos(ArrayList<Hecho> hechos, ArrayList<CriterioDePertenencia> filtros){
        ArrayList<Hecho> hechosFiltrados = new ArrayList<>();

        for(Hecho h : hechos) {
            for(CriterioDePertenencia c : filtros) {
                if(c.cumpleCriterio(h)){
                    hechosFiltrados.add(h);
                    break;
                }
            }
        }
        return hechosFiltrados;
    }
}
