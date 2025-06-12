package clases;

import java.time.LocalDate;

public class SolicitudEliminacion {
     private String descripcion;
    private Usuario usuario;
    private EstadoSolicitud estadoSolicitud;
    private Usuario resueltoPor;
    private LocalDate fechaResolucion;
    private LocalDate fechaSolicitud;
    private Hecho hecho;

    public boolean aceptar() {
        return true;
    }

    public boolean rechazar() {
        return true;
    }

    public EstadoSolicitud getEstado() {
        return this.estadoSolicitud;
    }

}
