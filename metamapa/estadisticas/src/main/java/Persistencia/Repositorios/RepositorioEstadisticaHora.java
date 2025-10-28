package Persistencia.Repositorios;

import Persistencia.BDUtils;
import Persistencia.EstadisticaHoraEntidad;
import Persistencia.EstadisticaProvinciaEntidadColeccion;
import jakarta.persistence.EntityManager;

import java.util.List;

public class RepositorioEstadisticaHora {
    private static RepositorioEstadisticaHora instancia;

    private RepositorioEstadisticaHora() {

    }

    public static RepositorioEstadisticaHora get() {
        if (instancia == null) {
            instancia = new RepositorioEstadisticaHora();
        }
        return instancia;
    }

    public void insert(EstadisticaHoraEntidad estadisticaHora) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(estadisticaHora);
            em.getTransaction().commit();
        }
    }

    public EstadisticaHoraEntidad findById (Integer id) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(EstadisticaHoraEntidad.class, id);
        }
    }

    public List<EstadisticaHoraEntidad> listAll () {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            return em.createQuery("FROM EstadisticaHoraEntidad ", EstadisticaHoraEntidad.class).getResultList();
        }
    }

    public void delete (Integer id){
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM EstadisticaHoraEntidad WHERE id = :id", EstadisticaHoraEntidad.class).setParameter("id", id).executeUpdate();
        }
    }
}
