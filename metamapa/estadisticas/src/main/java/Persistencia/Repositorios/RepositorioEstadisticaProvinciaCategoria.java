package Persistencia.Repositorios;

import Modelo.EstadisticaProvinciaCategoria;
import Persistencia.BDUtils;
import jakarta.persistence.EntityManager;

import java.util.List;

public class RepositorioEstadisticaProvinciaCategoria {
    private static RepositorioEstadisticaProvinciaCategoria instancia;

    private RepositorioEstadisticaProvinciaCategoria() {

    }

    public static RepositorioEstadisticaProvinciaCategoria get() {
        if (instancia == null) {
            instancia = new RepositorioEstadisticaProvinciaCategoria();
        }
        return instancia;
    }

    public void insert(EstadisticaProvinciaCategoria estadisticaProvincia) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(estadisticaProvincia);
            em.getTransaction().commit();
        }
    }

    public EstadisticaProvinciaCategoria findById (Integer id) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(EstadisticaProvinciaCategoria.class, id);
        }
    }

    public List<EstadisticaProvinciaCategoria> listAll () {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            return em.createQuery("FROM EstadisticaProvinciaCategoria ", EstadisticaProvinciaCategoria.class).getResultList();
        }
    }

    public void delete (Integer id){
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM EstadisticaProvinciaCategoria WHERE id = :id", EstadisticaProvinciaCategoria.class).setParameter("id", id).executeUpdate();
        }
    }
}