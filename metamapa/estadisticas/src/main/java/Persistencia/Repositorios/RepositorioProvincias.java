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

    public ProvinciaEntidad findById (Integer id) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(ProvinciaEntidad.class, id);
        }
    }

    public List<ProvinciaEntidad> listAll () {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            return em.createQuery("FROM ProvinciaEntidad ", ProvinciaEntidad.class).getResultList();
        }
    }

    public void delete (Integer id){
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM ProvinciaEntidad WHERE id = :id", ProvinciaEntidad.class).setParameter("id", id).executeUpdate();
        }
    }
}
