package modelo.SolicitudEliminacion;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import modelo.Colecciones.Hecho;
import modelo.Colecciones.Cuenta;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Entity
@Table(name = "solicitudes_eliminacion")
public class SolicitudEliminacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "id_solicitante", nullable = true)
    private Cuenta solicitante;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "estado_id")
    private EstadoSolicitud estado;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "resuelto_por_id")
    private Cuenta resueltoPor;

    @Column(name = "fecha_solicitud", nullable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fechaSolicitud;

    @Column(name = "fecha_resolucion")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fechaResolucion;

    @JsonIgnore

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @JoinColumn(name = "hecho_id", nullable = false)
    private Hecho hecho;

    @Transient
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
            this.estado.handle(this, null); // Esto podría requerir revisión, pero lo dejo como estaba
        } else {
            this.estado = new EstadoPendiente();
        }
    }

    public SolicitudEliminacion() {
    }

    public SolicitudEliminacion(int id, String descripcion, Cuenta solicitante, EstadoSolicitud estado, Cuenta resueltoPor, LocalDate fechaResolucion, LocalDate fechaSolicitud, Hecho hecho) {
        this.id = id;
        this.descripcion = descripcion;
        this.solicitante = solicitante;
        this.estado = estado;
        this.resueltoPor = resueltoPor;
        this.fechaResolucion = fechaResolucion;
        this.fechaSolicitud = fechaSolicitud;
        this.hecho = hecho;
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

    public static boolean esValida(SolicitudEliminacion solicitud, List<String> errores) {
        if (solicitud == null) {
            errores.add("La solicitud no puede ser nula.");
            return false;
        }
        return true;
    }


    public void aceptar(Cuenta admin) {
        this.estado.aceptar(this, admin);

    }

    public void rechazar(Cuenta admin) {
        this.estado.rechazar(this, admin);
    }

    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("id", this.id);
        map.put("descripcion", this.descripcion);
        map.put("fechaSolicitud", this.fechaSolicitud != null ? this.fechaSolicitud.toString() : null);
        map.put("fechaResolucion", this.fechaResolucion != null ? this.fechaResolucion.toString() : null);

        if (this.hecho != null && this.hecho.getId() != null) {
            map.put("id_hecho", this.hecho.getId());
        } else {
            map.put("id_hecho", null);
        }

        if (this.solicitante != null && this.solicitante.getId() != null) {
            map.put("id_solicitante", this.solicitante.getId());
            map.put("nombre_solicitante", this.solicitante.getUser());
        } else {
            map.put("id_solicitante", null);
            map.put("nombre_solicitante", "Anónimo");
        }

        if (this.estado != null) {
            // Usamos getNombre para que el frontend reciba "PENDIENTE", "ACEPTADO", etc.
            map.put("estado", this.estado.getNombre());
        } else {
            map.put("estado", null);
        }

        return map;
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public EstadoSolicitud getEstado() { return this.estado; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public Cuenta getSolicitante() { return solicitante; }
    public void setSolicitante(Cuenta cuenta) { this.solicitante = cuenta; }
    public void setEstado(EstadoSolicitud estado) { this.estado = estado; }
    public Cuenta getResueltoPor() { return resueltoPor; }
    public void setResueltoPor(Cuenta resueltoPor) { this.resueltoPor = resueltoPor; }
    public LocalDate getFechaResolucion() { return fechaResolucion; }
    public void setFechaResolucion(LocalDate fechaResolucion) { this.fechaResolucion = fechaResolucion; }
    public LocalDate getFechaSolicitud() { return fechaSolicitud; }
    public void setFechaSolicitud(LocalDate fechaSolicitud) { this.fechaSolicitud = fechaSolicitud; }
    public Hecho getHecho() { return hecho; }
    public void setHecho(Hecho hecho) { this.hecho = hecho; }
}