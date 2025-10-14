package modelo.SolicitudEliminacion;

import modelo.Colecciones.Cuenta;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE) // o JOINED, según prefieras
@DiscriminatorColumn(name = "estado_solicitud")
abstract public class EstadoSolicitud {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(mappedBy = "estado", fetch = FetchType.LAZY)
    SolicitudEliminacion solicitudEliminacion;

    public EstadoSolicitud(SolicitudEliminacion solicitudEliminacion) {
        this.solicitudEliminacion = solicitudEliminacion;
    }

    public  EstadoSolicitud() {

    }

    public abstract void aceptar(Cuenta admin);
    public abstract void rechazar(Cuenta admin);

    public void handle(Cuenta cuenta){

        this.solicitudEliminacion.setFechaResolucion(LocalDate.now());
    }

    public void setSolicitud (SolicitudEliminacion solicitud) {
        this.solicitudEliminacion = solicitud;
    }


}
