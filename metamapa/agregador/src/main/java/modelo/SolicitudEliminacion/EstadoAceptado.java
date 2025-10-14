package modelo.SolicitudEliminacion;

import jakarta.persistence.*;
import modelo.Colecciones.Cuenta;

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