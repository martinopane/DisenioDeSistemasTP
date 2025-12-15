package Modelo.dtos;

public class SolicitudDTO {
    private HechoSolicitudDTO hecho;
    private String estado;

    public HechoSolicitudDTO getHecho() {
        return hecho;
    }

    public void setHecho(HechoSolicitudDTO hecho) {
        this.hecho = hecho;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public static class HechoSolicitudDTO {
        private int id;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }
    }
}
