package Persistencia.Repositorios;

import Modelo.EstadisticaHora;
import Persistencia.BDUtils;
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

    public void insert(EstadisticaHora estadisticaHora) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(estadisticaHora);
            em.getTransaction().commit();
        }
    }

    public EstadisticaHora findById (Integer id) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(EstadisticaHora.class, id);
        }
    }

    public List<EstadisticaHora> listAll () {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            return em.createQuery("FROM EstadisticaHora ", EstadisticaHora.class).getResultList();
        }
    }

    public void delete (Integer id){
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM EstadisticaHora WHERE id = :id", EstadisticaHora.class).setParameter("id", id).executeUpdate();
        }
    }
}
