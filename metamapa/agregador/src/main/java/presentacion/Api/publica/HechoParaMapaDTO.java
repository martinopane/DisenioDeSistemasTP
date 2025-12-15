package presentacion.Api.publica;


public class HechoParaMapaDTO {
    private String titulo;
    private Double latitud;
    private Double longitud;


    public HechoParaMapaDTO(String titulo, Double latitud, Double longitud) {
        this.titulo = titulo;
        this.latitud = latitud;
        this.longitud = longitud;
    }

    public String getTitulo() { return titulo; }
    public Double getLatitud() { return latitud; }
    public Double getLongitud() { return longitud; }
}