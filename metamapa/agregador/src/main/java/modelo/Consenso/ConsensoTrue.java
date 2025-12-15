
package modelo.Consenso;

import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Hecho;
import java.util.List;


public class ConsensoTrue implements Consenso {


    @Override
    public boolean consensuado(Hecho hecho, List<Fuente> fuentes) {

        return true;
    }
}