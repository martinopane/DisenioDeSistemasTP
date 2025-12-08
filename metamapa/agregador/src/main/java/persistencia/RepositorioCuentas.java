package persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import modelo.Colecciones.Cuenta;

import java.util.List;

public class RepositorioCuentas {
    private static RepositorioCuentas instancia;

    public static RepositorioCuentas getInstancia() {
        if (instancia == null) {
            instancia = new RepositorioCuentas();
        }
        return instancia;
    }

    public Cuenta buscarPorKeycloakId(String keycloakId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {

            String jpql = "SELECT c FROM Cuenta c WHERE c.keycloakId = :kId";
            TypedQuery<Cuenta> query = em.createQuery(jpql, Cuenta.class);
            query.setParameter("kId", keycloakId);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    public Cuenta buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Cuenta.class, id);
        } finally {
            em.close();
        }
    }

    public List<Cuenta> listarTodas() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            // Traemos también el Contribuyente para mostrar nombres reales
            String jpql = "SELECT c FROM Cuenta c LEFT JOIN FETCH c.contribuyente";
            return em.createQuery(jpql, Cuenta.class).getResultList();
        } finally {
            em.close();
        }
    }

    public void actualizar(Cuenta cuenta) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(cuenta);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }


}