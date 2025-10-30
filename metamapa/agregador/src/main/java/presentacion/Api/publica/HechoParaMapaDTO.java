package presentacion.Api.publica;

// Este DTO es una clase simple para transportar solo los datos necesarios
public class HechoParaMapaDTO {
    private String titulo;
    private Double latitud;
    private Double longitud;

    // Constructor que usaremos en la consulta HQL
    public HechoParaMapaDTO(String titulo, Double latitud, Double longitud) {
        this.titulo = titulo;
        this.latitud = latitud;
        this.longitud = longitud;
    }

    // Getters (necesarios para el serializador JSON)
    public String getTitulo() { return titulo; }
    public Double getLatitud() { return latitud; }
    public Double getLongitud() { return longitud; }
}