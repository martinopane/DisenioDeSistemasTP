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
    private SolicitudEliminacion solicitudEliminacion;

    public EstadoSolicitud(SolicitudEliminacion solicitudEliminacion) {
        this.solicitudEliminacion = solicitudEliminacion;
    }

    protected EstadoSolicitud() {

    }

    public void handle(Cuenta cuenta){
        solicitudEliminacion.setFechaResolucion(LocalDate.now());
        solicitudEliminacion.setResueltoPor(cuenta);
    }
}
