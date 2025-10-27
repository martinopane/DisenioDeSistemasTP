package modelo.Normalizacion;

import modelo.Colecciones.Hecho;

public interface Normalizador {
    public String normalizar(String cadena);

    void normalizar(Hecho hechoExterno);
}
