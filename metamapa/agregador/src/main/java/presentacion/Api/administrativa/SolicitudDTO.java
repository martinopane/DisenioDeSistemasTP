package presentacion.Api.administrativa;
import modelo.Colecciones.Ubicacion;
import modelo.SolicitudEliminacion.SolicitudEliminacion;
import java.time.format.DateTimeFormatter;

public class SolicitudDTO {
    public Integer id;
    public String descripcion; // Motivo
    public String fechaSolicitud;
    public String estado;

    // Datos del solicitante
    public String nombre_solicitante;

    // Datos del Hecho (Objeto anidado simple)
    public HechoResumenDTO hecho;

    public static class HechoResumenDTO {
        public Long id;
        public String titulo;
    }

    // Constructor que mapea desde la Entidad
    public SolicitudDTO(SolicitudEliminacion solicitud) {
        this.id = solicitud.getId();
        this.descripcion = solicitud.getDescripcion();
        this.fechaSolicitud = solicitud.getFechaSolicitud() != null ?
                solicitud.getFechaSolicitud().format(DateTimeFormatter.ISO_DATE) : null;
        this.estado = solicitud.getEstado().getClass().getSimpleName(); // O una lógica mejor para el nombre

        if (solicitud.getSolicitante() != null) {
            this.nombre_solicitante = solicitud.getSolicitante().getUser();
        } else {
            this.nombre_solicitante = "Desconocido";
        }

        if (solicitud.getHecho() != null) {
            this.hecho = new HechoResumenDTO();
            this.hecho.id = solicitud.getHecho().getId();
            this.hecho.titulo = solicitud.getHecho().getTitulo();
        }
    }
}