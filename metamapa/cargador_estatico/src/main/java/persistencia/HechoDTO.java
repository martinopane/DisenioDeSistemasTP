package persistencia;

import java.time.LocalDate;

// Objeto simple solo para transferencia de datos. No tiene lógica ni persistencia.
public class HechoDTO {
    public String titulo;
    public String descripcion;
    public String categoria;
    public double latitud;
    public double longitud;
    public LocalDate fechaHecho;
    public String pais = "Argentina"; // Podemos asignar valores por defecto aquí
    public String ciudad = "Desconocido";
    public String localidad = "Desconocido";
    public String origen;
}