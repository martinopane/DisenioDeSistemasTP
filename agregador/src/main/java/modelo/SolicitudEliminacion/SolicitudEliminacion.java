package modelo.SolicitudEliminacion;

import modelo.Colecciones.Coleccion;
import modelo.Colecciones.Hecho;
import modelo.Colecciones.Cuenta;

import java.time.LocalDate;
import java.util.List;

public class SolicitudEliminacion {
    private Integer id;
    private String descripcion;
    private Cuenta solicitante;
    private EstadoSolicitud estado;
    private Cuenta resueltoPor;
    private LocalDate fechaResolucion;
    private LocalDate fechaSolicitud;
    private Hecho hecho;
    private DetectorSpam detector;

    public SolicitudEliminacion(Integer id, String descripcion, Cuenta solicitante, EstadoSolicitud estado, LocalDate fechaResolucion, LocalDate fechaSolicitud, Hecho hecho) {
        this.id = id;
        this.descripcion = descripcion;
        this.solicitante = solicitante;
        this.estado = estado;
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

    public static boolean esValida(SolicitudEliminacion solicitud, List<String> errores) {

        if (solicitud == null) {
            errores.add("La solicitud no puede ser nula.");
            return false;
        }

        return true;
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

    public Integer getId() {
        return id;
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
