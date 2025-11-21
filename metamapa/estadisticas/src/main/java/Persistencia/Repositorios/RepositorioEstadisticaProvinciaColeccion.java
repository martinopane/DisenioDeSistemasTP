package Persistencia.Repositorios;

import Modelo.EstadisticaProvinciaCategoria;
import Modelo.EstadisticaProvinciaColeccion;
import Modelo.GeneracionEstadisticas;
import Persistencia.BDUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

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
        EntityManager em = BDUtils.getEntityManager();
        try {
            BDUtils.comenzarTransaccion(em);
            em.persist(estadisticaProvincia);
            em.getTransaction().commit();
        }
        finally {
            em.close();
        }
    }

    public List<EstadisticaProvinciaColeccion> findByColeccion (long idColeccion) {
        EntityManager em = BDUtils.getEntityManager();
        try {
            Long g = RepositorioGeneracion.get().getLastGeneracionEstadistica();

            return em.createQuery(
                            "SELECT e FROM EstadisticaProvinciaColeccion e " +
                                    "WHERE e.coleccion.id = :idCategoria " +
                                    "AND e.reporte.id = :idReporte " +
                                    "ORDER BY e.cantidad DESC",
                            EstadisticaProvinciaColeccion.class)
                    .setParameter("idCategoria", idColeccion)
                    .setParameter("idReporte", g)
                    .getResultList();
        }
        catch (NoResultException e){
            return null;
        }
        finally {
            em.close();
        }
    }
}
