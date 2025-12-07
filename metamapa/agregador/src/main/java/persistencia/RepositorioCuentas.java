package persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import modelo.Colecciones.Cuenta;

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


}