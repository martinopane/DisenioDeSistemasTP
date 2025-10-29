package modelo.Consenso;

import modelo.Colecciones.Hecho;
import modelo.Colecciones.Fuentes.Fuente;

import java.util.ArrayList;
import java.util.List;

public class ConsensoAbsoluto implements Consenso{


    public ConsensoAbsoluto() {
        super();
    }

    @Override
    public boolean consensuado(Hecho hecho, List<Fuente> fuentes) {
        for (Fuente fuente : fuentes){
            if(!fuente.getHechos().contains(hecho)){
                return false;
            }
        }
        return true;
    }
}
