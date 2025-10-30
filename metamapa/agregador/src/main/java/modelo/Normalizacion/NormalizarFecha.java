package modelo.Normalizacion;
import modelo.Colecciones.Hecho;

public class NormalizarFecha implements Normalizador{
    @Override
    public String normalizar(String cadena) {
        return cadena;
    }
    @Override
    public void normalizar(Hecho hecho) {
        // Dado que hecho.fechaHecho ya es un LocalDate, asumimos que
        // el parseo se hizo antes.
        System.out.println("Normalizando Fecha (actualmente sin operación).");
    }
}
