package persistencia;

import modelo.Colecciones.Hecho;
import jakarta.persistence.EntityManager;

import modelo.Colecciones.Fuentes.Fuente;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.NoResultException;
import java.util.List;


public class RepositorioHechos {

    private EntityManager entityManager;

    public RepositorioHechos(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void save(Hecho hecho) {
        entityManager.getTransaction().begin();
        entityManager.persist(hecho);
        entityManager.getTransaction().commit();
    }


    public List<Hecho> findAll() {
        return entityManager.createQuery("from Hecho", Hecho.class).getResultList();
    }


}