package logica.SolicitudEliminacion;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import logica.*;

import java.time.LocalDate;

@Entity
@Table(name = "solicitudes_eliminacion")
public class SolicitudEliminacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @ManyToOne(fetch = FetchType.EAGER, optional = true)
    @JoinColumn(name = "id_solicitante", nullable = true)
    private Cuenta solicitante; // Placeholder

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "estado_id")
    private EstadoSolicitud estado; // Se moverá a logica

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "resuelto_por_id")
    private Cuenta resueltoPor; // Placeholder

    @Column(name = "fecha_solicitud", nullable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fechaSolicitud;

    @Column(name = "fecha_resolucion")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fechaResolucion;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hecho_id", nullable = false)
    private Hecho hecho;

    @Transient
    private DetectorSpam detector;

    // ... (Constructores de SolicitudEliminacion.java) ...
    public SolicitudEliminacion() {
    }

    public SolicitudEliminacion(String descripcion, LocalDate fecha, Cuenta solicitante, Hecho hecho) {
        this.descripcion = descripcion;
        this.fechaSolicitud = fecha;
        this.solicitante = solicitante;
        this.hecho = hecho;
        this.detector = DetectorSpam.getInstancia();

        if (detector.esSpam(descripcion)) {
            this.estado = new EstadoRechazado();
            this.fechaResolucion = LocalDate.now();
        } else {
            this.estado = new EstadoPendiente();
        }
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

    public Cuenta getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(Cuenta cuenta) {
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

    public void aceptar(Cuenta admin) {
        this.fechaResolucion = LocalDate.now();
        this.estado = new EstadoAceptado();
        this.estado.handle(this, admin);
    }

    public void rechazar(Cuenta admin) {
        this.fechaResolucion = LocalDate.now();
        this.estado = new EstadoRechazado();
        this.estado.handle(this, admin );
    }
}