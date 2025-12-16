package modelo.Normalizacion;
import modelo.Colecciones.Hecho;
import java.time.LocalDate;

public class NormalizarFecha implements Normalizador{
    @Override
    public String normalizar(String cadena) {
        return cadena;
    }

    @Override
    public void normalizar(Hecho hecho) {
        LocalDate fecha = hecho.getFechaHecho();
        LocalDate hoy = LocalDate.now();

        // CASO 1: Fecha Nula, le asignamos la de hoy
        if (fecha == null) {
            System.out.println("[NormalizarFecha] Fecha nula en '" + hecho.getTitulo() + "'. Se asigna fecha actual.");
            hecho.setFechaHecho(hoy);
            return;
        }

        // CASO 2: si es una fecha en el Futuro, la bajamos a la de hoy
        if (fecha.isAfter(hoy)) {
            System.out.println("[NormalizarFecha] Fecha futura (" + fecha + ") detectada. Se ajusta a hoy.");
            hecho.setFechaHecho(hoy);
        }
    }
}
