package modelo.Consenso;

import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Hecho;

// 1. Importar java.util.List
import java.util.List;
// 2. (Opcional) Eliminar import java.util.ArrayList si ya no se usa

public interface Consenso {
    boolean consensuado(Hecho hecho, List<Fuente> fuentes);
}
