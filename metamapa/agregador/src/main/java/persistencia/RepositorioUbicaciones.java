package persistencia;

import jakarta.persistence.EntityTransaction;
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

    public Ubicacion save(Ubicacion ubicacion) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();

            Ubicacion persistida;
            try {

                if(ubicacion.getProvincia() == null && ubicacion.getLocalidad() == null){
                    persistida = em.createQuery("FROM Ubicacion u where u.pais = :pais", Ubicacion.class)
                            .setParameter("pais", ubicacion.getPais())
                            .getSingleResult();
                }
                else if(ubicacion.getLocalidad() == null){
                    persistida = em.createQuery("FROM Ubicacion u where u.pais = :pais and u.provincia = :provincia", Ubicacion.class)
                            .setParameter("pais", ubicacion.getPais())
                            .setParameter("provincia", ubicacion.getProvincia())
                            .getSingleResult();
                }
                else{
                    persistida = em.createQuery("FROM Ubicacion u where u.pais = :pais and u.provincia = :provincia and u.localidad = :localidad", Ubicacion.class)
                            .setParameter("pais", ubicacion.getPais())
                            .setParameter("provincia", ubicacion.getProvincia())
                            .setParameter("localidad", ubicacion.getLocalidad())
                            .getSingleResult();
                }
            } catch (NoResultException e) {

                em.persist(ubicacion);
                persistida = ubicacion;
            }

            tx.commit();
            return persistida;

        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }


    public Map<String, Ubicacion> findAllAsMap() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Ubicacion> ubicaciones = em.createQuery("FROM Ubicacion", Ubicacion.class).getResultList();


            return ubicaciones.stream()
                    .collect(Collectors.toMap(
                            Ubicacion::getCoordenadasKey,
                            Function.identity(),
                            (u1, u2) -> u1
                    ));
        } finally {
            em.close();
        }
    }

    public Ubicacion buscarPorUbicacionEstandarizada(String pais, String ciudad, String localidad) {

        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Ubicacion> query = em.createQuery(
                    "SELECT u FROM Ubicacion u WHERE u.pais = :pais AND u.localidad = :ciudad AND u.localidad = :localidad", Ubicacion.class);

            query.setParameter("pais", pais);
            query.setParameter("ciudad", ciudad);
            query.setParameter("localidad", localidad);

            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

}