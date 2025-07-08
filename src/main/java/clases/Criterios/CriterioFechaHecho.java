package clases.Criterios;

import clases.Colecciones.Hecho;

import java.time.LocalDate;

public class CriterioFechaHecho {

    private LocalDate fechaMinima;
    private LocalDate fechaMaxima;

    public CriterioFechaHecho(LocalDate fechaMinima, LocalDate fechaMaxima) {
        this.fechaMinima = fechaMinima;
        this.fechaMaxima = fechaMaxima;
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
        return hecho.getFechaHecho().isAfter(fechaMinima) && hecho.getFechaHecho().isBefore(fechaMaxima);
    }
}
