package Persistencia.Repositorios;

import Modelo.EstadisticaProvinciaColeccion;
import Persistencia.BDUtils;
import jakarta.persistence.EntityManager;

import java.util.List;

public class RepositorioEstadisticaProvinciaColeccion {
    private static RepositorioEstadisticaProvinciaColeccion instancia;

    private RepositorioEstadisticaProvinciaColeccion() {

    }

    public static RepositorioEstadisticaProvinciaColeccion get() {
        if (instancia == null) {
            instancia = new RepositorioEstadisticaProvinciaColeccion();
        }
        return instancia;
    }

    public void insert(EstadisticaProvinciaColeccion estadisticaProvincia) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(estadisticaProvincia);
            em.getTransaction().commit();
        }
    }

    public EstadisticaProvinciaColeccion findById (Integer id) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(EstadisticaProvinciaColeccion.class, id);
        }
    }

    public List<EstadisticaProvinciaColeccion> listAll () {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            return em.createQuery("FROM EstadisticaProvinciaColeccion ", EstadisticaProvinciaColeccion.class).getResultList();
        }
    }

    public void delete (Integer id){
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM EstadisticaProvinciaColeccion WHERE id = :id", EstadisticaProvinciaColeccion.class).setParameter("id", id).executeUpdate();
        }
    }
}
