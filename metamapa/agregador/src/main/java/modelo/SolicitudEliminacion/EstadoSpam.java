package modelo.SolicitudEliminacion;

import jakarta.persistence.*;
import modelo.Colecciones.Cuenta;

@Entity
@DiscriminatorValue("SPAM")
public class EstadoSpam extends EstadoSolicitud {

    public EstadoSpam() {}

    @Override
    public void aceptar(SolicitudEliminacion solicitud, Cuenta admin) {
        System.out.println("Error: Una solicitud marcada como SPAM no puede ser aceptada.");
    }

    @Override
    public void rechazar(SolicitudEliminacion solicitud, Cuenta admin) {
        System.out.println("Info: La solicitud ya está marcada como SPAM.");
    }

    @Override
    public String getNombre() {
        return "SPAM";
    }
}