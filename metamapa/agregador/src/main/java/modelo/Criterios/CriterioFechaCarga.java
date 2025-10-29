package modelo.Criterios;

import jakarta.persistence.Entity;
import modelo.Colecciones.Hecho;

import java.time.LocalDate;

@Entity
public class CriterioFechaCarga extends CriterioDePertenencia {

    private LocalDate fechaMinima;
    private LocalDate fechaMaxima;

    public CriterioFechaCarga(LocalDate fechaMinima, LocalDate fechaMaxima) {
        this.fechaMinima = fechaMinima;
        this.fechaMaxima = fechaMaxima;
    }

    public CriterioFechaCarga() {

    }

    public LocalDate getFechaMinima() {
        return fechaMinima;
    }

    public void setFechaMinima(LocalDate fechaMinima) {
        this.fechaMinima = fechaMinima;
    }

    public LocalDate getFechaMaxima() {
        return fechaMaxima;
    }

    public void setFechaMaxima(LocalDate fechaMaxima) {
        this.fechaMaxima = fechaMaxima;
    }

    public  boolean cumpleCriterio (Hecho hecho){
       return hecho.getFechaCarga().isAfter(fechaMinima) && hecho.getFechaCarga().isBefore(fechaMaxima);
    }

}
