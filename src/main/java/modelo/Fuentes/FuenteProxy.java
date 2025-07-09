package modelo.Fuentes;

import modelo.Colecciones.Hecho;

import java.util.ArrayList;
import java.util.List;

public abstract class FuenteProxy {

    public List<Hecho> importarHechos() {
        return new ArrayList<>();
    }

}
