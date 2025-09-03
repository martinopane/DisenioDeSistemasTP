package modelo.Consenso;



import modelo.Colecciones.Hecho;
import modelo.Colecciones.Fuentes.Fuente;

import java.util.ArrayList;

public class ConsensoMayoriaSimple implements Consenso {
    @Override
    public boolean consensuado(Hecho hecho, ArrayList<Fuente> fuentes) {
        int cantidadFuentes = fuentes.size();
        int apariciones = 0;
        for (Fuente fuente : fuentes) {
            if(fuente.importarHechos("").contains(hecho)) {
                apariciones++;
            }
        }
        return apariciones >= cantidadFuentes / 2;
    }
}
