package modelo.SolicitudEliminacion;
import jakarta.persistence.*;

@Entity
@DiscriminatorValue("RECHAZADO")
public class EstadoRechazado extends EstadoSolicitud{

    protected EstadoRechazado() {
    }

}
