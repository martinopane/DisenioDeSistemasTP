package modelo.Criterios;

import jakarta.persistence.Entity;
import modelo.Colecciones.Hecho;

import java.time.LocalDate;

@Entity
public class CriterioFechaHecho extends CriterioDePertenencia {

    private LocalDate fechaMinima;
    private LocalDate fechaMaxima;

    public CriterioFechaHecho(LocalDate fechaMinima, LocalDate fechaMaxima) {
        this.fechaMinima = fechaMinima;
        this.fechaMaxima = fechaMaxima;
    }

    public CriterioFechaHecho() {

    }

    // ... (tus getters y setters pueden quedar igual) ...

    // 2. Añadir @Override
    @Override
    public boolean cumpleCriterio(Hecho hecho) {
        // 3. Mejorar la lógica para manejar fechas nulas (opcionales)
        if (hecho.getFechaHecho() == null) {
            return false;
        }

        boolean cumpleMinima = true;
        boolean cumpleMaxima = true;

        if (this.fechaMinima != null) {
            cumpleMinima = hecho.getFechaHecho().isAfter(this.fechaMinima) || hecho.getFechaHecho().isEqual(this.fechaMinima);
        }
        if (this.fechaMaxima != null) {
            cumpleMaxima = hecho.getFechaHecho().isBefore(this.fechaMaxima) || hecho.getFechaHecho().isEqual(this.fechaMaxima);
        }

        return cumpleMinima && cumpleMaxima;
    }
}