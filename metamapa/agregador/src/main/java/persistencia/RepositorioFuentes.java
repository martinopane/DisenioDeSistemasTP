package persistencia;

import jakarta.persistence.EntityManager;
import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Fuentes.TipoFuente;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.NoResultException;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class RepositorioFuentes {

    private static RepositorioFuentes instancia;

    // Constructor privado para evitar instanciación externa
    private RepositorioFuentes() {


    }

    // Metodo estático para obtener la instancia única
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

    public List<Fuente> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {

            return em.createQuery("FROM Fuente", Fuente.class).getResultList();
        } finally {
            em.close();
        }
    }

}