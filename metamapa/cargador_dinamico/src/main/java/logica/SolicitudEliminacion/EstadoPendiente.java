package logica.SolicitudEliminacion;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import logica.Cuenta;


@Entity
@DiscriminatorValue("PENDIENTE")
public class EstadoPendiente extends EstadoSolicitud {


    public EstadoPendiente() {

    }

    @Override
    public void aceptar(SolicitudEliminacion solicitud, Cuenta admin) {

        solicitud.setEstado(new EstadoAceptado());


          super.handle(solicitud, admin);
    }

    @Override
    public void rechazar(SolicitudEliminacion solicitud, Cuenta admin) {

        solicitud.setEstado(new EstadoRechazado());


        super.handle(solicitud, admin);
    }

    @Override
    public String getNombre() {
        return "PENDIENTE";
    }


}
