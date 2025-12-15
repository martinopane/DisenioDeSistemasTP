package persistencia;

import jakarta.persistence.*;
import modelo.Colecciones.Coleccion;
import modelo.Colecciones.Hecho;
import modelo.SolicitudEliminacion.SolicitudEliminacion;

import java.time.LocalDate;
import java.util.*;

import modelo.SolicitudEliminacion.EstadoPendiente;

import static java.util.Arrays.asList;

public class RepositorioSolicitudes {

    private static RepositorioSolicitudes instancia;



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

            String jpql = "SELECT s FROM SolicitudEliminacion s " +
                    "LEFT JOIN FETCH s.solicitante " +
                    "LEFT JOIN FETCH s.hecho " +
                    "WHERE s.id = :id";

            SolicitudEliminacion solicitud = em.createQuery(jpql, SolicitudEliminacion.class)
                    .setParameter("id", id)
                    .getSingleResult();

            return Optional.of(solicitud);
        } catch (NoResultException e) {
            return Optional.empty();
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
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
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

    public List<SolicitudEliminacion> listAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {

            String jpql = "SELECT s FROM SolicitudEliminacion s " +
                    "LEFT JOIN FETCH s.solicitante " +
                    "LEFT JOIN FETCH s.hecho h " +
                    "LEFT JOIN FETCH h.ubicacion " +
                    "LEFT JOIN FETCH h.contenidosMultimedia ";

            return em.createQuery(jpql, SolicitudEliminacion.class).getResultList();
        } finally {
            em.close();
        }
    }

    public List<SolicitudEliminacion> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {

            String jpql = "SELECT s FROM SolicitudEliminacion s " +
                    "LEFT JOIN FETCH s.solicitante " +
                    "LEFT JOIN FETCH s.hecho h " +
                    "LEFT JOIN FETCH h.ubicacion " +
                    "LEFT JOIN FETCH h.contenidosMultimedia " +
                    "WHERE TYPE(s.estado) = EstadoPendiente";

            return em.createQuery(jpql, SolicitudEliminacion.class).getResultList();
        } finally {
            em.close();
        }
    }

    public List<SolicitudEliminacion> obtenerPorSolicitante(Long idUsuario) {
        EntityManager em = JPAUtil.getEntityManager();
        try {

            String jpql = "SELECT s FROM SolicitudEliminacion s WHERE s.solicitante.id = :idUsuario ORDER BY s.fechaSolicitud DESC";
            TypedQuery<SolicitudEliminacion> query = em.createQuery(jpql, SolicitudEliminacion.class);
            query.setParameter("idUsuario", idUsuario);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

}





