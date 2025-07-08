package clases.SolicitudEliminacion;

import clases.Hecho;
import clases.Usuario;

import java.time.LocalDate;

public class SolicitudEliminacion {
    private String descripcion;
    private Usuario solicitante;
    private EstadoSolicitud estado;
    private Usuario resueltoPor;
    private LocalDate fechaResolucion;
    private LocalDate fechaSolicitud;
    private Hecho hecho;
    private DetectorSpam detector;

    public SolicitudEliminacion(String descripcion, Usuario usuario, Usuario resueltoPor, LocalDate fechaResolucion, LocalDate fechaSolicitud, Hecho hecho) {
        this.descripcion = descripcion;
        this.solicitante = usuario;
        this.estado = new EstadoPendiente();
        this.resueltoPor = resueltoPor;
        this.fechaResolucion = fechaResolucion;
        this.fechaSolicitud = fechaSolicitud;
        this.hecho = hecho;
    }

    public void aceptar() {
        this.fechaResolucion = LocalDate.now();
        this.hecho.setVisible(false);
        this.estado = EstadoSolicitud.ACEPTADO;
    }

    public void rechazar() {
        this.estado = EstadoSolicitud.RECHAZADO;
    }

    public EstadoSolicitud getEstado() {
        return this.estado;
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

    public void setEstado(EstadoSolicitud estado) {
        this.estado = estado;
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
