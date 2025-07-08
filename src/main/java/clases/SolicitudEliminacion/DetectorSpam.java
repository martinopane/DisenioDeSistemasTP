package clases.SolicitudEliminacion;

public class DetectorSpam {
    private static DetectorSpam instancia;

    public boolean esSpam(String texto) {
        return true;
    }

    private DetectorSpam() {

    }

    public static DetectorSpam getInstancia() {
        if(instancia == null) {
            instancia = new DetectorSpam();
        }
        return instancia;
    }
}
