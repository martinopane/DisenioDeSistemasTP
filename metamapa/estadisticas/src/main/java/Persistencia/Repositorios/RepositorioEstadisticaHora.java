package Persistencia.Repositorios;

import Modelo.EstadisticaHora;
import Modelo.EstadisticaHoraCategoria;
import Modelo.EstadisticaProvinciaCategoria;
import Modelo.GeneracionEstadisticas;
import Persistencia.BDUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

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

    public List<EstadisticaHoraCategoria> findByCategoria (long idCategoria) {
        EntityManager em = BDUtils.getEntityManager();
        try {
            Long g = RepositorioGeneracion.get().getLastGeneracionEstadistica();

            return em.createQuery(
                            "SELECT e FROM EstadisticaHoraCategoria e " +
                                    "WHERE e.categoria.id = :idCategoria " +
                                    "AND e.reporte.id = :idReporte " +
                                    "ORDER BY e.cantidad DESC",
                            EstadisticaHoraCategoria.class)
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

    public void insert(EstadisticaHora estadisticaHora) {
        EntityManager em = BDUtils.getEntityManager();
        try {
            BDUtils.comenzarTransaccion(em);
            em.persist(estadisticaHora);
            em.getTransaction().commit();
        }
        finally {
            em.close();
        }
    }
}
