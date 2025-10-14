package modelo.SolicitudEliminacion;
import jakarta.persistence.*;
import modelo.Colecciones.Cuenta;

@Entity
@DiscriminatorValue("RECHAZADO")
public class EstadoRechazado extends EstadoSolicitud {


    public EstadoRechazado(SolicitudEliminacion solicitud) {
        super(solicitud); // Llama al constructor del padre
    }

    public EstadoRechazado() {

    }
    // ------------------------------------

    @Override
    public void aceptar(Cuenta admin) {

    }

    @Override
    public void rechazar(Cuenta admin) {

    }
}