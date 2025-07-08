package clases.Fuentes;

import clases.Colecciones.Hecho;

import java.util.ArrayList;
import java.util.List;

public abstract class FuenteProxy {

    public List<Hecho> importarHechos() {
        return new ArrayList<>();
    }

}
