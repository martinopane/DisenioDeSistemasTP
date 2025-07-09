package modelo.Colecciones;

import modelo.Fuentes.Fuente;

import java.util.ArrayList;

public interface Consenso {
    public boolean consensuado(Hecho hecho, ArrayList<Fuente> fuentes);
}
