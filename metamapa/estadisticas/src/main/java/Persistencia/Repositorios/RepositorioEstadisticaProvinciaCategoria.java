package Persistencia.Repositorios;

import Modelo.Categoria;
import Modelo.EstadisticaProvinciaCategoria;
import Modelo.GeneracionEstadisticas;
import Persistencia.BDUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RepositorioEstadisticaProvinciaCategoria {
    private static RepositorioEstadisticaProvinciaCategoria instancia;

    private RepositorioEstadisticaProvinciaCategoria() {

    }

    public static RepositorioEstadisticaProvinciaCategoria get() {
        if (instancia == null) {
            instancia = new RepositorioEstadisticaProvinciaCategoria();
        }
        return instancia;
    }

    public void insert(EstadisticaProvinciaCategoria estadisticaProvincia) {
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

    public List<EstadisticaProvinciaCategoria> findByCategoria (long idCategoria) {
        EntityManager em = BDUtils.getEntityManager();
        try {
            Long g = RepositorioGeneracion.get().getLastGeneracionEstadistica();

            return em.createQuery(
                            "SELECT e FROM EstadisticaProvinciaCategoria e " +
                                    "WHERE e.categoria.id = :idCategoria " +
                                    "AND e.reporte.id = :idReporte " +
                                    "ORDER BY e.cantidad DESC",
                            EstadisticaProvinciaCategoria.class)
                    .setParameter("idCategoria", idCategoria)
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