package persistencia;

import modelo.Colecciones.Hecho;
import jakarta.persistence.EntityManager;

import modelo.Colecciones.Fuentes.Fuente;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.NoResultException;
import java.util.List;

public class RepositorioHechos {

    private static RepositorioHechos instancia;

    // Constructor privado para evitar instanciación externa
    private RepositorioHechos(){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("agregador-PU");
        this.entityManager = emf.createEntityManager();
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





}