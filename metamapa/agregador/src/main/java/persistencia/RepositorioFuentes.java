package persistencia;

import jakarta.persistence.EntityManager;
import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Fuentes.TipoFuente;
import jakarta.persistence.NoResultException;

import java.util.*;

// --- AÑADIR ESTOS IMPORTS ---
import java.util.stream.Collectors;
import java.util.function.Function;

public class RepositorioFuentes {

    private static RepositorioFuentes instancia;

    private RepositorioFuentes() {}

    public static RepositorioFuentes get() {
        if (instancia == null) {
            instancia = new RepositorioFuentes();
        }
        return instancia;
    }

    public List<Fuente> findByTipoFuente(TipoFuente tipo) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("FROM Fuente f LEFT JOIN FETCH f.hechos WHERE f.tipoFuente = :tipo", Fuente.class)
                    .setParameter("tipo", tipo)
                    .getResultList();
        } catch (NoResultException e) {
            return new ArrayList<>();
        } finally {
            em.close();
        }
    }

    public Fuente buscarFuenteExistente(TipoFuente tipo, String url) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                            "FROM Fuente f LEFT JOIN FETCH f.hechos WHERE f.tipoFuente = :tipo AND f.url = :url",
                            Fuente.class)
                    .setParameter("tipo", tipo)
                    .setParameter("url", url)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }


    public void save(Fuente fuente) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(fuente);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e; // Relanzar para que la tarea de carga sepa que falló
        } finally {
            em.close();
        }
    }

    public List<Fuente> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT DISTINCT f FROM Fuente f LEFT JOIN FETCH f.hechos", Fuente.class).getResultList();

        } finally {
            em.close();
        }
    }

    // --- AÑADIR ESTE MÉTODO ---
    public Map<TipoFuente, Fuente> findAllAsMap() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Fuente> fuentes = em.createQuery("FROM Fuente", Fuente.class).getResultList();
            // Convierte la lista en un mapa para búsqueda rápida
            return fuentes.stream()
                    .collect(Collectors.toMap(Fuente::getTipoFuente, Function.identity(), (f1, f2) -> f1));
        } finally {
            em.close();
        }
    }
}