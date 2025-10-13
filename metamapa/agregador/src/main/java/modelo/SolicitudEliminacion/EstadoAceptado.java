package modelo.SolicitudEliminacion;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("ACEPTADO")
public class EstadoAceptado extends EstadoSolicitud {

    protected EstadoAceptado() {

    }
}
