
package modelo.Consenso;

import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Hecho;
import java.util.List;


public class ConsensoTrue implements Consenso {

    // 2. Añade la anotación @Override
    @Override
    public boolean consensuado(Hecho hecho, List<Fuente> fuentes) {
        // Esta implementación simple siempre devuelve true,
        // (ideal para la Entrega 3 donde no se especifica un consenso inicial)
        return true;
    }
}