package persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import modelo.Colecciones.Etiqueta;

public class RepositorioEtiquetas {
    private final EntityManager entityManager;

    public RepositorioEtiquetas(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public Etiqueta buscarPorNombre(String nombre) {
        // 4. Obtenemos el EntityManager de JPAUtil en cada llamada
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Etiqueta> query = em.createQuery(
                    "SELECT e FROM Etiqueta e WHERE e.nombreEtiqueta = :nombreEtiqueta", Etiqueta.class);
            query.setParameter("nombreEtiqueta", nombre);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {

            em.close();
        }
    }


}