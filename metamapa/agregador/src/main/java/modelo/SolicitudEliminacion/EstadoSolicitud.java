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



    public  EstadoSolicitud() {

    }

    public abstract void aceptar(SolicitudEliminacion solicitud, Cuenta admin);
    public abstract void rechazar(SolicitudEliminacion solicitud, Cuenta admin);


    public void handle(SolicitudEliminacion solicitud, Cuenta admin){
        solicitud.setFechaResolucion(LocalDate.now());
        solicitud.setResueltoPor(admin);
    }

    public void setSolicitud (SolicitudEliminacion solicitud) {
    }

    public Long getId() {
        return id;
    }

    public abstract String getNombre(); //obliga a las clases hijas a devolver su nomrbe si es PENDIENTE, ACEPATDO Y BLA


}
