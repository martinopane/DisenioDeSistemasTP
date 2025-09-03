package modelo.Consenso;

import modelo.Colecciones.Hecho;
import modelo.Colecciones.Fuentes.Fuente;

import java.util.ArrayList;

public class ConsensoAbsoluto implements Consenso{

    @Override
    public boolean consensuado(Hecho hecho, ArrayList<Fuente> fuentes) {
        for (Fuente fuente : fuentes){
            if(!fuente.importarHechos("").contains(hecho)){
                return false;
            }
        }
        return true;
    }
}
