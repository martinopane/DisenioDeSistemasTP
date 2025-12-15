package modelo.SolicitudEliminacion;
import jakarta.persistence.*;
import modelo.Colecciones.Cuenta;
import modelo.Colecciones.Hecho; // Import necesario

@Entity
@DiscriminatorValue("PENDIENTE")
public class EstadoPendiente extends EstadoSolicitud {

    public EstadoPendiente() {
    }

    @Override
    public void aceptar(SolicitudEliminacion solicitud, Cuenta admin) {

        Hecho hecho = solicitud.getHecho();
        if (hecho != null) {
            hecho.setVisible(false);
        }


        solicitud.setEstado(new EstadoAceptado());


        super.handle(solicitud, admin);
    }

    @Override
    public void rechazar(SolicitudEliminacion solicitud, Cuenta admin) {

        solicitud.setEstado(new EstadoRechazado());
        super.handle(solicitud, admin);
    }

    @Override
    public String getNombre() {
        return "PENDIENTE";
    }
}