package modelo.SolicitudEliminacion;
import jakarta.persistence.*;
import modelo.Colecciones.Cuenta;
import modelo.Colecciones.Hecho; // Import necesario

@Entity
@DiscriminatorValue("SPAM")
public class EstadoSpam extends EstadoSolicitud {

    public EstadoSpam() {
    }

    @Override
    public void aceptar(SolicitudEliminacion solicitud, Cuenta admin) {

    }

    @Override
    public void rechazar(SolicitudEliminacion solicitud, Cuenta admin) {


    }

    @Override
    public String getNombre() {
        return "SPAM";
    }
}
