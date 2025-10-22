package Persistencia.Repositorios;

import Persistencia.*;
import jakarta.persistence.EntityManager;

import java.util.List;

public class RepositorioEstadisticasProvincia {
    private static RepositorioEstadisticasProvincia instancia;

    private RepositorioEstadisticasProvincia() {

    }

    public static RepositorioEstadisticasProvincia get() {
        if (instancia == null) {
            instancia = new RepositorioEstadisticasProvincia();
        }
        return instancia;
    }

    public void insert (EstadisticaProvinciaEntidad e) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(e);
            em.getTransaction().commit();
        }
    }

    public EstadisticaProvinciaEntidad findById (Integer id) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(EstadisticaProvinciaEntidad.class, id);
        }
    }

    public List<EstadisticaProvinciaEntidad> listAll () {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            return em.createQuery("FROM EstadisticaProvincia ", EstadisticaProvinciaEntidad.class).getResultList();
        }
    }

    public void delete (Integer id){
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM EstadisticaProvincia WHERE id = :id", EstadisticaProvinciaEntidad.class).setParameter("id", id).executeUpdate();
        }
    }
}
