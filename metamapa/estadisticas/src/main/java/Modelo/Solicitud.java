package Modelo;

public class Solicitud {
    private int idHecho;
    private boolean esSpam;

    public Solicitud(int idHecho, boolean esSpam) {
        this.idHecho = idHecho;
        this.esSpam = esSpam;
    }

    public int getIdHecho() {
        return idHecho;
    }

    public void setIdHecho(int idHecho) {
        this.idHecho = idHecho;
    }

    public boolean isEsSpam() {
        return esSpam;
    }

    public void setEsSpam(boolean esSpam) {
        this.esSpam = esSpam;
    }
}

