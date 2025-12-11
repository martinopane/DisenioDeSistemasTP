package presentacion.Api.administrativa;
import modelo.Colecciones.Ubicacion;
import modelo.Colecciones.ContenidoMultimedia; // Asegurate de importar tu modelo real
import modelo.SolicitudEliminacion.SolicitudEliminacion;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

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
        public UbicacionDTO ubicacion;          // Nuevo campo
        public List<MultimediaDTO> multimedia;
    }

    public static class UbicacionDTO {
        public String provincia;
        public String localidad;
    }

    public static class MultimediaDTO {
        public Long id;
        public String tipo;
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
        if (solicitud.getHecho().getUbicacion() != null) {
            this.hecho.ubicacion = new UbicacionDTO();
            this.hecho.ubicacion.provincia = solicitud.getHecho().getUbicacion().getProvincia();
            this.hecho.ubicacion.localidad = solicitud.getHecho().getUbicacion().getLocalidad(); // Revisá si es getLocalidad()
        }

        // Mapeo de Multimedia
        if (solicitud.getHecho().getContenidosMultimedia() != null) {
            this.hecho.multimedia = solicitud.getHecho().getContenidosMultimedia().stream()
                    .map(m -> {
                        MultimediaDTO dto = new MultimediaDTO();
                        dto.id = m.getId();
                        // dto.tipo = m.getTipo(); // Si tienes un campo tipo
                        return dto;
                    })
                    .collect(Collectors.toList());
        }
    }
}