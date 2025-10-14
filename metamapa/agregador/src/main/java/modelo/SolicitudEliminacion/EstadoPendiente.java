package modelo.SolicitudEliminacion;
import jakarta.persistence.*;
import modelo.Colecciones.Cuenta;

@Entity
@DiscriminatorValue("PENDIENTE")
public class EstadoPendiente extends EstadoSolicitud {


    public EstadoPendiente() {

    }

    @Override
    public void aceptar(SolicitudEliminacion solicitud, Cuenta admin) {
        // 1. Cambia el estado de la solicitud a "Aceptado"
        solicitud.setEstado(new EstadoAceptado());

        // 2. Llama al método 'handle' del padre para actualizar la fecha y el admin.
          super.handle(solicitud, admin);
    }

    @Override
    public void rechazar(SolicitudEliminacion solicitud, Cuenta admin) {
        // 1. Cambia el estado de la solicitud a "Rechazado"
        solicitud.setEstado(new EstadoRechazado());

        // 2. Llama a 'handle' para finalizar.
        super.handle(solicitud, admin);
    }

    @Override
    public String getNombre() {
        return "PENDIENTE";
    }


}
