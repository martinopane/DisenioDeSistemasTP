package persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import logica.Cuenta;

public class RepositorioCuentas {

    private static RepositorioCuentas instancia;

    private RepositorioCuentas() {}

    public static RepositorioCuentas getInstancia() {
        if (instancia == null) {
            instancia = new RepositorioCuentas();
        }
        return instancia;
    }


    public Cuenta buscarPorUsuario(String nombreUsuario) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("FROM Cuenta c WHERE c.user = :usuario", Cuenta.class)
                    .setParameter("usuario", nombreUsuario)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }
}