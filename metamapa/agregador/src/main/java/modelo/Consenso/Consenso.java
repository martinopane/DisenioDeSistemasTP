package modelo.Consenso;

import modelo.Colecciones.Hecho;
import modelo.Colecciones.Fuentes.Fuente;

import java.util.ArrayList;

public interface Consenso {

    public boolean consensuado(Hecho hecho, ArrayList<Fuente> fuentes);
}
