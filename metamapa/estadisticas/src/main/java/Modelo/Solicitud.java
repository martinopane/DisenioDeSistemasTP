package Modelo;

public class Solicitud {
    private boolean esSpam;

    public Solicitud(boolean esSpam) {
        this.esSpam = esSpam;
    }

    public boolean isEsSpam() {
        return esSpam;
    }

    public void setEsSpam(boolean esSpam) {
        this.esSpam = esSpam;
    }
}

