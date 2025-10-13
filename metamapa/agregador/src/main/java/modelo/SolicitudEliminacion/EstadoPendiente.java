package modelo.SolicitudEliminacion;
import jakarta.persistence.*;

@Entity
@DiscriminatorValue("PENDIENTE")
public class EstadoPendiente extends EstadoSolicitud {

    protected EstadoPendiente() {

    }
}
