package modelo.Consenso;

import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Hecho;

// 1. Importar java.util.List
import java.util.List;


public interface Consenso {
    boolean consensuado(Hecho hecho, List<Fuente> fuentes);
}
