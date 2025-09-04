package persistencia;

import modelo.Colecciones.Coleccion;
import modelo.SolicitudEliminacion.SolicitudEliminacion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import modelo.SolicitudEliminacion.EstadoPendiente;

import static java.util.Arrays.asList;

public class RepositorioSolicitudes {
    private static RepositorioSolicitudes instancia;

    // Constructor privado para evitar instanciación externa
    private RepositorioSolicitudes() {
        // inicialización
    }

    // Metodo estático para obtener la instancia única
    public static RepositorioSolicitudes get() {
        if (instancia == null) {
            instancia = new RepositorioSolicitudes();
        }
        return instancia;
    }

    private final List<SolicitudEliminacion> solicitudes = new ArrayList<>();

    public List<SolicitudEliminacion> getSolicitudes() {
        // Lógica para inicializar el repositorio, como cargar datos desde un archivo o base de datos
        SolicitudEliminacion mimi = new SolicitudEliminacion(0, "Ilegal", null, null, LocalDate.of(2024, 6, 1), LocalDate.now(), null);
        //mimi.setId(1);
        //mimi.setNombre("Mimi");
        //mimi.setRaza(Raza.PERRO);
        //Coleccion felix = new Coleccion();
        //.setId(2);
        //felix.setNombre("Felix");
        //felix.setRaza(Raza.GATO);
        //Coleccion bob = new Coleccion();
        //bob.setId(3);
        //bob.setNombre("Bob");
        //bob.setRaza(Raza.GATO);
        //Coleccion pachi = new Coleccion();
       //pachi.setId(4);
        //pachi.setNombre("Pachi");
        //pachi.setRaza(Raza.PERRO);
        //pachi.setActiva(false);
        return asList(mimi);
        //return asList(mimi, felix, bob, pachi);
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
        */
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


}