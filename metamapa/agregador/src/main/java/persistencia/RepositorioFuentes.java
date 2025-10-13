package persistencia;

import jakarta.persistence.EntityManager;
import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Fuentes.TipoFuente;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.NoResultException;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class RepositorioFuentes {

    private static RepositorioFuentes instancia;

    // Constructor privado para evitar instanciación externa
    private RepositorioFuentes() {
        Map<String, String> props = new HashMap<>();
        props.put("jakarta.persistence.jdbc.url", "jdbc:mysql://" + System.getenv("DB_HOST") + ":" + System.getenv("DB_PORT") + "/" + System.getenv("DB_SCHEMA") + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
        props.put("jakarta.persistence.jdbc.user", System.getenv("DB_USER"));
        props.put("jakarta.persistence.jdbc.password", System.getenv("DB_PASS"));

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("agregador-PU", props);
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