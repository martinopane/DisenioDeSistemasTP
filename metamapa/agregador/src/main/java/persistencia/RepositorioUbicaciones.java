package persistencia;

import modelo.Colecciones.Ubicacion;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import modelo.Colecciones.Ubicacion;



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

    public Ubicacion buscarPorUbicacionEstandarizada(String pais, String ciudad, String localidad) {

            EntityManager entityManager = JPAUtil.getEntityManager();
        try {
            TypedQuery<Ubicacion> query = entityManager.createQuery(
                    "SELECT u FROM Ubicacion u WHERE u.pais = :pais AND u.ciudad = :ciudad AND u.localidad = :localidad", Ubicacion.class);

            query.setParameter("pais", pais);
            query.setParameter("ciudad", ciudad);
            query.setParameter("localidad", localidad);

            return query.getSingleResult();
        } catch (NoResultException e) {
            return null; // No encontrada
        }
    }

}