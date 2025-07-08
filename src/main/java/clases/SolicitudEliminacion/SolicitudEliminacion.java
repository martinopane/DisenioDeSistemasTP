package clases.SolicitudEliminacion;

import clases.Colecciones.Hecho;
import clases.Colecciones.Cuenta;

import java.time.LocalDate;

public class SolicitudEliminacion {
    private String descripcion;
    private Cuenta solicitante;
    private EstadoSolicitud estado;
    private Cuenta resueltoPor;
    private LocalDate fechaResolucion;
    private LocalDate fechaSolicitud;
    private Hecho hecho;
    private DetectorSpam detector;

    public SolicitudEliminacion(String descripcion, Cuenta cuenta, LocalDate fechaResolucion, LocalDate fechaSolicitud, Hecho hecho) {
        this.descripcion = descripcion;
        this.solicitante = cuenta;
        this.resueltoPor = null;
        this.fechaResolucion = fechaResolucion;
        this.fechaSolicitud = fechaSolicitud;
        this.hecho = hecho;
        detector = DetectorSpam.getInstancia();

        if(detector.esSpam(descripcion)){
            this.estado.handle(null);
        } else {
            this.estado = new EstadoPendiente(this);
        }
    }

    public void aceptar(Cuenta admin) {
        this.fechaResolucion = LocalDate.now();
        this.estado = new EstadoAceptado(this);
        this.estado.handle(admin);
    }

    public void rechazar(Cuenta admin) {
        this.fechaResolucion = LocalDate.now();
        this.estado = new EstadoRechazado(this);
        this.estado.handle(admin);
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

    public Cuenta getUsuario() {
        return solicitante;
    }

    public void setUsuario(Cuenta cuenta) {
        this.solicitante = cuenta;
    }

    public void setEstado(EstadoSolicitud estado) {
        this.estado = estado;
    }

    public Cuenta getResueltoPor() {
        return resueltoPor;
    }

    public void setResueltoPor(Cuenta resueltoPor) {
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
