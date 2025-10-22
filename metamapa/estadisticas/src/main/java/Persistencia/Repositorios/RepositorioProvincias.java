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

    public void insert (ProvinciaEntidad provinciaEntidad) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(provinciaEntidad);
            em.getTransaction().commit();
        }
    }

    public List<ProvinciaEntidad> listAll () {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            return em.createQuery("FROM ProvinciaEntidad ", ProvinciaEntidad.class).getResultList();
        }
    }
}
