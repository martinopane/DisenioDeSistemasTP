package persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import logica.Hecho;
import logica.SolicitudEliminacion.SolicitudEliminacion;


import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class RepositorioSolicitudes {

    private static RepositorioSolicitudes instancia;


    // Constructor privado para evitar instanciación externa
    private RepositorioSolicitudes() {

    }


    public static RepositorioSolicitudes getSolicitudInstancia() {
        if (instancia == null) {
            instancia = new RepositorioSolicitudes();
        }
        return instancia;
    }

    public static RepositorioSolicitudes get() {
        if (instancia == null) {
            instancia = new RepositorioSolicitudes();
        }
        return instancia;
    }

    public Optional<SolicitudEliminacion> obtenerPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            // em.find() es la forma más eficiente de buscar por clave primaria
            SolicitudEliminacion solicitud = em.find(SolicitudEliminacion.class, id);
            // Optional.ofNullable maneja el caso de que find() devuelva null
            return Optional.ofNullable(solicitud);
        } finally {
            em.close();
        }
    }

    public void guardar(SolicitudEliminacion solicitud) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(solicitud);
            em.getTransaction().commit();
        } finally {
            em.close();
        }

    }

    public void actualizar(SolicitudEliminacion solicitud) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(solicitud);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public List<SolicitudEliminacion> obtenerPorHecho(Hecho hecho) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("FROM SolicitudEliminacion WHERE hecho = :hecho",
                    SolicitudEliminacion.class)
                    .setParameter("hecho", hecho)
                    .getResultList();
        } catch (NoResultException e) {
            return Collections.emptyList();
        }
        finally {
            em.close();
        }
    }

    public List<SolicitudEliminacion> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("FROM SolicitudEliminacion", SolicitudEliminacion.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

}





