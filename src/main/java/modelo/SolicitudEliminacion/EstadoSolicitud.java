package modelo.SolicitudEliminacion;

import modelo.Colecciones.Cuenta;

import java.time.LocalDate;

public class EstadoSolicitud {
    private SolicitudEliminacion solicitudEliminacion;

    public EstadoSolicitud(SolicitudEliminacion solicitudEliminacion) {
        this.solicitudEliminacion = solicitudEliminacion;
    }

    public void handle(Cuenta cuenta){
        solicitudEliminacion.setFechaResolucion(LocalDate.now());
        solicitudEliminacion.setResueltoPor(cuenta);
    }
}
