package persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import modelo.Colecciones.Cuenta;

import java.util.List;

public class RepositorioCuentas {
    private static RepositorioCuentas instancia;
    private EntityManager em;

    public RepositorioCuentas() {
        // implementación existente
    }
    public RepositorioCuentas(EntityManager em) {
        this.em = em;
    }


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

    public Cuenta buscarPorNombre(String nombreUsuario) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            // El campo en la entidad se llama 'user'
            String jpql = "SELECT c FROM Cuenta c WHERE c.user = :nombre";
            TypedQuery<Cuenta> query = em.createQuery(jpql, Cuenta.class);
            query.setParameter("nombre", nombreUsuario);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    public modelo.Colecciones.Rol buscarRolPorNombre(String nombre) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT r FROM Rol r WHERE r.nombre = :nombre", modelo.Colecciones.Rol.class)
                    .setParameter("nombre", nombre)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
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

    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Cuenta cuenta = em.find(Cuenta.class, id);
            if (cuenta != null) {
                em.remove(cuenta);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public Cuenta buscarPorEmail(String email) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            String jpql = "SELECT c FROM Cuenta c WHERE c.email = :email";
            TypedQuery<Cuenta> query = em.createQuery(jpql, Cuenta.class);
            query.setParameter("email", email);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }


}