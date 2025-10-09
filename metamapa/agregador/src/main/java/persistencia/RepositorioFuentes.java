package persistencia;

import jakarta.persistence.EntityManager;
import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Fuentes.TipoFuente;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.NoResultException;

import java.util.Optional;

public class RepositorioFuentes {

    private final EntityManager entityManager;

    public RepositorioFuentes(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public Optional<Fuente> findByTipoFuente(TipoFuente tipo) {
        try {
            Fuente fuente = entityManager.createQuery("SELECT f FROM Fuente f WHERE f.tipoFuente = :tipo", Fuente.class)
                    .setParameter("tipo", tipo)
                    .getSingleResult();
            return Optional.of(fuente);
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    public void save(Fuente fuente) {
        entityManager.getTransaction().begin();
        entityManager.persist(fuente);
        entityManager.getTransaction().commit();
    }
}