package Persistencia.Repositorios;

import Modelo.*;
import Persistencia.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class RepositorioEstadisticasSolicitudes {
    private static RepositorioEstadisticasSolicitudes instancia;

    private RepositorioEstadisticasSolicitudes() {

    }

    public static RepositorioEstadisticasSolicitudes get() {
        if (instancia == null) {
            instancia = new RepositorioEstadisticasSolicitudes();
        }
        return instancia;
    }

    public EstadisticaSolicitudes insert (EstadisticaSolicitudes estadisticaSolicitudes) {
        EntityManager em = BDUtils.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(estadisticaSolicitudes);
            em.getTransaction().commit();
        } catch (PersistenceException e){
            e.printStackTrace();
            System.out.println(e.getMessage());
        } finally {
            em.close();
        }

        return estadisticaSolicitudes;
    }

    public void update (EstadisticaSolicitudes estadisticaSolicitudes) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.merge(estadisticaSolicitudes);
            em.getTransaction().commit();
        }
    }

    public EstadisticaSolicitudes getLastEstadistica() {
        Long g = RepositorioGeneracion.get().getLastGeneracionEstadistica();

        EntityManager em = BDUtils.getEntityManager();

        try {
            return em.createQuery("SELECT e from EstadisticaSolicitudes e where e.reporte.id = :idReporte", EstadisticaSolicitudes.class)
                    .setParameter("idReporte", g)
                    .getSingleResult();
        }
        catch (NoResultException e){
            return null;
        }
        finally {
            em.close();
        }
    }
}
