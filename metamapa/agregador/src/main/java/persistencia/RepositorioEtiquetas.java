package persistencia;

import modelo.Colecciones.Etiqueta;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class  RepositorioEtiquetas {

    private static RepositorioEtiquetas instancia;

    public RepositorioEtiquetas() {}

    public static RepositorioEtiquetas getInstancia() {
        if (instancia == null) {
            instancia = new RepositorioEtiquetas();
        }
        return instancia;
    }

    public List<Etiqueta> listarTodas() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT e FROM Etiqueta e ORDER BY e.nombreEtiqueta", Etiqueta.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Etiqueta buscarPorNombre(String nombre) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Etiqueta> query = em.createQuery("SELECT e FROM Etiqueta e WHERE LOWER(e.nombreEtiqueta) = LOWER(:nombre)", Etiqueta.class);
            query.setParameter("nombre", nombre);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    public Etiqueta buscarONueva(String nombre) {
        Etiqueta existente = buscarPorNombre(nombre);
        if (existente != null) {
            return existente;
        }

        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Etiqueta nueva = new Etiqueta(nombre);
            em.persist(nueva);
            em.getTransaction().commit();
            return nueva;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();

            return buscarPorNombre(nombre);
        } finally {
            em.close();
        }
    }
}