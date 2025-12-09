package persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import modelo.Colecciones.Etiqueta;

public class RepositorioEtiquetas {

    // Constructor vacío
    public RepositorioEtiquetas() {
    }

    public Etiqueta buscarPorNombre(String nombre) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT e FROM Etiqueta e WHERE e.nombreEtiqueta = :nombre", Etiqueta.class)
                    .setParameter("nombre", nombre)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    public void guardar(Etiqueta etiqueta) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(etiqueta);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}