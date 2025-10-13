package persistencia;

import modelo.Colecciones.Coleccion;
import modelo.SolicitudEliminacion.SolicitudEliminacion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import modelo.SolicitudEliminacion.EstadoPendiente;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.NoResultException;
import static java.util.Arrays.asList;

public class RepositorioSolicitudes {

    private static RepositorioSolicitudes instancia;
    private final EntityManagerFactory emf;



    // Constructor privado para evitar instanciación externa
    private RepositorioSolicitudes() {

        this.emf = Persistence.createEntityManagerFactory("agregador-PU");
    }

    // Metodo estático para obtener la instancia única
    public static RepositorioSolicitudes getSolicitudInstancia() {
        if (instancia == null) {
            instancia = new RepositorioSolicitudes();
        }
        return instancia;
    }








    /*
    private final List<SolicitudEliminacion> solicitudes = new ArrayList<>();

    public List<SolicitudEliminacion> getSolicitudes() {



    }

    public Optional<SolicitudEliminacion> getSolicitud(Integer idBuscado) {
        return this.getSolicitudes().stream()
                .filter(c -> c.getId().equals(idBuscado))
                .findFirst();
        // Implementación alternativa sin Optional:
        /*
        for (SolicitudEliminacion solicitud : getSolicitudes()) {
            if (SolicitudEliminacion.getIdentificador().equals(id)) {
                return solicitud;
            }
        }
        return null; // o lanzar una excepción si no se encuentra

    }

    public SolicitudEliminacion agregarSolicitud(SolicitudEliminacion nuevaSolicitud) {
        List<String> errores = new ArrayList<>();

        if (!SolicitudEliminacion.esValida(nuevaSolicitud, errores)) {
            throw new IllegalArgumentException("Solicitud inválida: " + String.join(", ", errores));
        }

        solicitudes.add(nuevaSolicitud);
        return nuevaSolicitud;
    }

    public void actualizarSolicitud(Integer id, SolicitudEliminacion solicitud) {
        solicitudes.removeIf(c -> c.getId().equals(id));
        solicitudes.add(solicitud);
    }
*/

}