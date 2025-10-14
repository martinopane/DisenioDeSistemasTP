package persistencia;

import jakarta.persistence.EntityManager;
import modelo.Colecciones.Coleccion;
import modelo.Colecciones.Hecho;
import modelo.SolicitudEliminacion.SolicitudEliminacion;

import java.time.LocalDate;
import java.util.*;

import modelo.SolicitudEliminacion.EstadoPendiente;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.NoResultException;
import static java.util.Arrays.asList;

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

    public SolicitudEliminacion obtenerPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("FROM SolicitudEliminacion WHERE id = :id", SolicitudEliminacion.class)
                    .setParameter("id", id)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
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
}




    /*
    private final List<SolicitudEliminacion> solicitudes = new ArrayList<>();

    public List<SolicitudEliminacion> getSolicitudes() {

    }

    public Optional<SolicitudEliminacion> getSolicitud(Integer idBuscado) {
        return this.getSolicitudes().stream()
                .filter(c -> c.getId().equals(idBuscado))
                .findFirst();
        // Implementación alternativa sin Optional:
        /*
        for (SolicitudEliminacion solicitud : getSolicitudes()) {
            if (SolicitudEliminacion.getIdentificador().equals(id)) {
                return solicitud;
            }
        }
        return null; // o lanzar una excepción si no se encuentra

    }

*/



