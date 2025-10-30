package persistencia;

import jakarta.persistence.*;
import jakarta.persistence.NoResultException;
import logica.Fuentes.Fuente;
import logica.Fuentes.TipoFuente;
import java.util.Optional;

// Placeholder basado en el uso en HechoController
public class RepositorioFuentes {

    private static RepositorioFuentes instancia;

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
        } finally {
            em.close();
        }
    }
}