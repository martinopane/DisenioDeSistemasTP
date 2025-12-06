package Modelo.dtos;

public class SolicitudDTO {
    private int id_hecho;
    private String estado;

    public int getId_hecho() {
        return id_hecho;
    }

    public void setId_hecho(int id_hecho) {
        this.id_hecho = id_hecho;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
