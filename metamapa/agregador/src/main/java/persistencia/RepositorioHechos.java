package persistencia;

import modelo.Colecciones.Hecho;
import jakarta.persistence.EntityManager;
import jakarta.persistence.*;
import modelo.Colecciones.Fuentes.Fuente;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.NoResultException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RepositorioHechos {

    private static RepositorioHechos instancia;
    private final EntityManagerFactory emf;

    // Constructor privado para evitar instanciación externa
    private RepositorioHechos(){
        Map<String, String> props = new HashMap<>();
        props.put("jakarta.persistence.jdbc.url", "jdbc:mysql://" + System.getenv("DB_HOST") + ":" + System.getenv("DB_PORT") + "/" + System.getenv("DB_SCHEMA") + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
        props.put("jakarta.persistence.jdbc.user", System.getenv("DB_USER"));
        props.put("jakarta.persistence.jdbc.password", System.getenv("DB_PASS"));

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("agregador-PU", props);
        this.entityManager = emf.createEntityManager();
        this.emf = emf;
    }

    // Metodo estático para obtener la instancia única
    public static RepositorioHechos getInstancia() {
        if (instancia == null) {
            instancia = new RepositorioHechos();
        }
        return instancia;
    }

    private EntityManager entityManager;

    public void save(Hecho hecho) {
        entityManager.getTransaction().begin();
        entityManager.persist(hecho);
        entityManager.getTransaction().commit();
    }


    public List<Hecho> findAll() {
        return entityManager.createQuery("from Hecho", Hecho.class).getResultList();
    }

    public Hecho findById(Integer id) {
        try {
            return entityManager.createQuery("from Hecho where id = :id", Hecho.class)
                    .setParameter("id", id)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    public Hecho obtenerPorId(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            // entityManager.find() es la forma más directa y eficiente
            // de buscar una entidad por su clave primaria.
            return em.find(Hecho.class, id);
        } finally {
            em.close();
        }
    }




}