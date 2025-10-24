package Persistencia.Repositorios;

import Persistencia.BDUtils;
import Persistencia.EstadisticaProvinciaEntidadCategoria;
import Persistencia.EstadisticaProvinciaEntidadColeccion;
import jakarta.persistence.EntityManager;

import java.util.List;

public class RepositorioEstadisticaColeccionProvincia {
    private static RepositorioEstadisticaColeccionProvincia instancia;

    private RepositorioEstadisticaColeccionProvincia() {

    }

    public static RepositorioEstadisticaColeccionProvincia get() {
        if (instancia == null) {
            instancia = new RepositorioEstadisticaColeccionProvincia();
        }
        return instancia;
    }

    public void insert(EstadisticaProvinciaEntidadColeccion estadisticaProvincia) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(estadisticaProvincia);
            em.getTransaction().commit();
        }
    }

    public EstadisticaProvinciaEntidadColeccion findById (Integer id) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(EstadisticaProvinciaEntidadColeccion.class, id);
        }
    }

    public List<EstadisticaProvinciaEntidadColeccion> listAll () {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            return em.createQuery("FROM EstadisticaProvinciaEntidadColeccion ", EstadisticaProvinciaEntidadColeccion.class).getResultList();
        }
    }

    public void delete (Integer id){
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM EstadisticaProvinciaEntidadColeccion WHERE id = :id", EstadisticaProvinciaEntidadColeccion.class).setParameter("id", id).executeUpdate();
        }
    }
}
