package persistencia;

import jakarta.persistence.EntityManager;
import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Fuentes.TipoFuente;
import jakarta.persistence.NoResultException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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

    public Optional<Fuente> findByTipoFuente(TipoFuente tipo) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Fuente fuente = em.createQuery("FROM Fuente WHERE tipoFuente = :tipo", Fuente.class)
                    .setParameter("tipo", tipo)
                    .getSingleResult();
            return Optional.of(fuente);
        } catch (NoResultException e) {
            return Optional.empty();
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