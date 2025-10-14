package modelo.SolicitudEliminacion;
import jakarta.persistence.*;
import modelo.Colecciones.Cuenta;

@Entity
@DiscriminatorValue("RECHAZADO")
public class EstadoRechazado extends EstadoSolicitud {



    public EstadoRechazado() {

    }
    // ------------------------------------

    @Override
    public void aceptar(SolicitudEliminacion solicitud, Cuenta admin) {

        System.out.println("No se puede aceptar una solicitud ya rechazada (lógica pendiente).");
    }

    @Override
    public void rechazar(SolicitudEliminacion solicitud, Cuenta admin) {

        System.out.println("La solicitud ya ha sido rechazada.");
    }

    @Override
    public String getNombre() {
        return "RECHAZADO";
    }
}