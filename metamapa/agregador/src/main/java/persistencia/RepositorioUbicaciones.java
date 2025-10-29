package persistencia;

import modelo.Colecciones.Ubicacion;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RepositorioUbicaciones {

    private static RepositorioUbicaciones instancia;

    private RepositorioUbicaciones() {}

    public static RepositorioUbicaciones getInstancia() {
        if (instancia == null) {
            instancia = new RepositorioUbicaciones();
        }
        return instancia;
    }

    public Map<String, Ubicacion> findAllAsMap() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Ubicacion> ubicaciones = em.createQuery("FROM Ubicacion", Ubicacion.class).getResultList();


            return ubicaciones.stream()
                    .collect(Collectors.toMap(
                            Ubicacion::getCoordenadasKey,
                            Function.identity(),
                            (u1, u2) -> u1 // Merge function en caso de claves duplicadas
                    ));
        } finally {
            em.close();
        }
    }
}