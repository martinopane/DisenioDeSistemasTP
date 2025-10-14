package modelo.SolicitudEliminacion;

import jakarta.persistence.*;
import modelo.Colecciones.Cuenta;

@Entity
@DiscriminatorValue("ACEPTADO")
public class EstadoAceptado extends EstadoSolicitud {


    public EstadoAceptado(SolicitudEliminacion solicitud) {
        super(solicitud); // Llama al constructor del padre
    }

    public EstadoAceptado() {

    }


    @Override
    public void aceptar(Cuenta admin) {


    }

    @Override
    public void rechazar(Cuenta admin) {


    }
}