package modelo.Criterios;

import jakarta.persistence.Entity;
import modelo.Colecciones.Hecho;

@Entity
public class CriterioTitulo extends CriterioDePertenencia {
    private String  titulo;

    public boolean cumpleCriterio(Hecho hecho) {
        return hecho.getTitulo().equalsIgnoreCase(titulo);
    }
}

