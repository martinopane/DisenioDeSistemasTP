package modelo.Criterios;

import jakarta.persistence.Entity;
import modelo.Colecciones.Hecho;

@Entity
public class CriterioTitulo extends CriterioDePertenencia {
    private String  titulo;

    public CriterioTitulo() {
    }

    public CriterioTitulo(String titulo) {
        this.titulo = titulo;
    }



    public boolean cumpleCriterio(Hecho hecho) {
        if (hecho == null || hecho.getTitulo() == null || this.titulo == null) {
            return false;
        }

        return hecho.getTitulo().toLowerCase().contains(this.titulo.toLowerCase());
    }
}

