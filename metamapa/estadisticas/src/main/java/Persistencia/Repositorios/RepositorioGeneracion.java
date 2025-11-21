package Persistencia.Repositorios;

import Modelo.EstadisticaHora;
import Modelo.GeneracionEstadisticas;
import Persistencia.BDUtils;
import jakarta.persistence.EntityManager;

import java.util.List;

public class RepositorioGeneracion {
    private static RepositorioGeneracion instancia;

    private RepositorioGeneracion() {

    }

    public static RepositorioGeneracion get() {
        if (instancia == null) {
            instancia = new RepositorioGeneracion();
        }
        return instancia;
    }

    public GeneracionEstadisticas insert(GeneracionEstadisticas reporte) {
        EntityManager em = BDUtils.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(reporte);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
        return reporte;
    }

    public Long getLastGeneracionEstadistica() {
        EntityManager em = BDUtils.getEntityManager();
        try {
            List<GeneracionEstadisticas> resultados = em.createQuery("FROM GeneracionEstadisticas ORDER BY fechaGeneracion desc", GeneracionEstadisticas.class).setMaxResults(1).getResultList();
            return resultados.isEmpty() ? null : resultados.getFirst().getId();
        }
        finally {
            em.close();
        }
    }

}
