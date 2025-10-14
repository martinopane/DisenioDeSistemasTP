package modelo.SolicitudEliminacion;
import jakarta.persistence.*;
import modelo.Colecciones.Cuenta;

@Entity
@DiscriminatorValue("PENDIENTE")
public class EstadoPendiente extends EstadoSolicitud {

    public EstadoPendiente(SolicitudEliminacion solicitud) {
        super(solicitud); // Llama al constructor del padre
    }
    public EstadoPendiente() {

    }

    @Override
    public void aceptar(Cuenta admin) {
        this.solicitudEliminacion.setEstado(new EstadoAceptado(this.solicitudEliminacion));
        this.solicitudEliminacion.setResueltoPor(admin);
        super.handle(admin);
    }

    @Override
    public void rechazar(Cuenta admin) {
        this.solicitudEliminacion.setEstado(new EstadoRechazado(this.solicitudEliminacion));
        this.solicitudEliminacion.setResueltoPor(admin);
        super.handle(admin);
    }


}
