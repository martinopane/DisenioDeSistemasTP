package Persistencia.Repositorios;

import Modelo.EstadisticasGenerales;
import Persistencia.BDUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;

import java.util.List;

public class RepositorioEstadisticasGenerales {
    private static RepositorioEstadisticasGenerales instancia;

    private RepositorioEstadisticasGenerales() {

    }

    public static RepositorioEstadisticasGenerales get() {
        if (instancia == null) {
            instancia = new RepositorioEstadisticasGenerales();
        }
        return instancia;
    }

    public void insert(EstadisticasGenerales estadistica) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(estadistica);
            em.getTransaction().commit();
        }
    }

    public EstadisticasGenerales getReciente(){
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            Query query = em.createQuery("from EstadisticasGenerales order by fecha desc", EstadisticasGenerales.class).setMaxResults(1);
            return (EstadisticasGenerales) query.getSingleResult();
        }
    }

    public EstadisticasGenerales findById (Integer id) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(EstadisticasGenerales.class, id);
        }
    }

    public List<EstadisticasGenerales> listAll () {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            return em.createQuery("FROM EstadisticasGenerales ", EstadisticasGenerales.class).getResultList();
        }
    }

    public void delete (Integer id){
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM EstadisticasGenerales WHERE id = :id", EstadisticasGenerales.class).setParameter("id", id).executeUpdate();
        }
    }
}
