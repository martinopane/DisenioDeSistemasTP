package logica.SolicitudEliminacion;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import logica.Cuenta;
;

@Entity
@DiscriminatorValue("ACEPTADO")
public class EstadoAceptado extends EstadoSolicitud {

    public EstadoAceptado() {

    }



    @Override
    public void aceptar(SolicitudEliminacion solicitud, Cuenta admin) {

        System.out.println("La solicitud ya ha sido aceptada.");
    }


    // Se actualiza la firma del método para que coincida con la clase padre.
    @Override
    public void rechazar(SolicitudEliminacion solicitud, Cuenta admin) {

        System.out.println("No se puede rechazar una solicitud ya aceptada (lógica pendiente).");
    }


    @Override
    public String getNombre() {
        return "ACEPTADO";
    }
}