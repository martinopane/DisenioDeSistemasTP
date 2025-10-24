package Persistencia.Repositorios;

import Persistencia.BDUtils;
import Persistencia.EstadisticaProvinciaEntidadColeccion;
import Persistencia.EstadisticasGeneralesEntidad;
import jakarta.persistence.EntityManager;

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

    public void insert(EstadisticasGeneralesEntidad estadistica) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(estadistica);
            em.getTransaction().commit();
        }
    }

    public EstadisticasGeneralesEntidad findById (Integer id) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(EstadisticasGeneralesEntidad.class, id);
        }
    }

    public List<EstadisticasGeneralesEntidad> listAll () {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            return em.createQuery("FROM EstadisticasGeneralesEntidad ", EstadisticasGeneralesEntidad.class).getResultList();
        }
    }

    public void delete (Integer id){
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM EstadisticasGeneralesEntidad WHERE id = :id", EstadisticasGeneralesEntidad.class).setParameter("id", id).executeUpdate();
        }
    }
}
