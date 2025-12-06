package modelo.Consenso;



import modelo.Colecciones.Hecho;
import modelo.Colecciones.Fuentes.Fuente;

import java.util.ArrayList;
import java.util.List;

public class ConsensoMayoriaSimple implements Consenso {
    @Override
    public boolean consensuado(Hecho hecho, List<Fuente> fuentes) {

        if (fuentes == null || fuentes.isEmpty()) {
            return false;
        }


        long contador = 0;
        for (Fuente fuente : fuentes) {
            if (fuente.mismoHecho(hecho)) {
                contador++;
            }
        }

        return contador > (fuentes.size() / 2.0);
}

}