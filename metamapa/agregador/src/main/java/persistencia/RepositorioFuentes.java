package persistencia;

import jakarta.persistence.EntityManager;
import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Fuentes.TipoFuente;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.NoResultException;

import java.util.Optional;

public class RepositorioFuentes {

    private static RepositorioFuentes instancia;

    // Constructor privado para evitar instanciación externa
    private RepositorioFuentes() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("agregador-PU");
        this.entityManager = emf.createEntityManager();
    }

    // Metodo estático para obtener la instancia única
    public static RepositorioFuentes get() {
        if (instancia == null) {
            instancia = new RepositorioFuentes();
        }
        return instancia;
    }

    private final EntityManager entityManager;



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