package clases;

import java.time.LocalDate;

public class SolicitudEliminacion implements DetectorSpam{
    private String descripcion;
    private Usuario usuario;
    private EstadoSolicitud estadoSolicitud;
    private Usuario resueltoPor;
    private LocalDate fechaResolucion;
    private LocalDate fechaSolicitud;
    private Hecho hecho;

    public SolicitudEliminacion(String descripcion, Usuario usuario, Usuario resueltoPor, LocalDate fechaResolucion, LocalDate fechaSolicitud, Hecho hecho) {
        this.descripcion = descripcion;
        this.usuario = usuario;
        this.estadoSolicitud = EstadoSolicitud.PENDIENTE;
        this.resueltoPor = resueltoPor;
        this.fechaResolucion = fechaResolucion;
        this.fechaSolicitud = fechaSolicitud;
        this.hecho = hecho;
    }

    public void aceptar() {
        this.fechaResolucion = LocalDate.now();
        this.hecho.setVisible(false);
        this.estadoSolicitud = EstadoSolicitud.ACEPTADO;
    }

    public void rechazar() {
        this.estadoSolicitud = EstadoSolicitud.RECHAZADO;
    }

    public EstadoSolicitud getEstado() {
        return this.estadoSolicitud;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public EstadoSolicitud getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public void setEstadoSolicitud(EstadoSolicitud estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }

    public Usuario getResueltoPor() {
        return resueltoPor;
    }

    public void setResueltoPor(Usuario resueltoPor) {
        this.resueltoPor = resueltoPor;
    }

    public LocalDate getFechaResolucion() {
        return fechaResolucion;
    }

    public void setFechaResolucion(LocalDate fechaResolucion) {
        this.fechaResolucion = fechaResolucion;
    }

    public LocalDate getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(LocalDate fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public Hecho getHecho() {
        return hecho;
    }

    public void setHecho(Hecho hecho) {
        this.hecho = hecho;
    }
}
