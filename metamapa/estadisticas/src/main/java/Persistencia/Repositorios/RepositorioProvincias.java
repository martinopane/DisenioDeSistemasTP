package Persistencia.Repositorios;

import Persistencia.*;
import jakarta.persistence.EntityManager;

import java.util.List;

public class RepositorioProvincias {
    private static RepositorioProvincias instancia;

    private RepositorioProvincias() {

    }

    public static RepositorioProvincias get() {
        if (instancia == null) {
            instancia = new RepositorioProvincias();
        }
        return instancia;
    }

    public void insert (Provincia provincia) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(provincia);
            em.getTransaction().commit();
        }
    }

    public List<Provincia> listAll () {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            return em.createQuery("FROM Provincia ", Provincia.class).getResultList();
        }
    }
}
