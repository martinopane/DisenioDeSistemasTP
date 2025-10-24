package Persistencia.Repositorios;

import Persistencia.BDUtils;
import Persistencia.CategoriaEntidad;
import Persistencia.EstadisticaHoraEntidad;
import Persistencia.EstadisticaProvinciaEntidadCategoria;
import jakarta.persistence.EntityManager;

import java.util.List;

public class RepositorioEstadisticaCategoriaProvincia {
    private static RepositorioEstadisticaCategoriaProvincia instancia;

    private RepositorioEstadisticaCategoriaProvincia() {

    }

    public static RepositorioEstadisticaCategoriaProvincia get() {
        if (instancia == null) {
            instancia = new RepositorioEstadisticaCategoriaProvincia();
        }
        return instancia;
    }

    public void insert(EstadisticaProvinciaEntidadCategoria estadisticaProvincia) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(estadisticaProvincia);
            em.getTransaction().commit();
        }
    }

    public EstadisticaProvinciaEntidadCategoria findById (Integer id) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(EstadisticaProvinciaEntidadCategoria.class, id);
        }
    }

    public List<EstadisticaProvinciaEntidadCategoria> listAll () {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            return em.createQuery("FROM EstadisticaProvinciaEntidadCategoria ", EstadisticaProvinciaEntidadCategoria.class).getResultList();
        }
    }

    public void delete (Integer id){
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM EstadisticaProvinciaEntidadCategoria WHERE id = :id", EstadisticaProvinciaEntidadCategoria.class).setParameter("id", id).executeUpdate();
        }
    }
}