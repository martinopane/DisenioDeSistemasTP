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
        // 1. Lógica de negocio: Ocultar el hecho (Soft Delete)
        Hecho hecho = solicitud.getHecho();
        if (hecho != null) {
            hecho.setVisible(false);
        }

        // 2. Cambia el estado de la solicitud a "Aceptado"
        solicitud.setEstado(new EstadoAceptado());

        // 3. Llama al método 'handle' del padre para actualizar fecha y admin
        super.handle(solicitud, admin);
    }

    @Override
    public void rechazar(SolicitudEliminacion solicitud, Cuenta admin) {
        // En rechazo, el hecho sigue visible, solo cambiamos estado de la solicitud
        solicitud.setEstado(new EstadoRechazado());
        super.handle(solicitud, admin);
    }

    @Override
    public String getNombre() {
        return "PENDIENTE";
    }
}