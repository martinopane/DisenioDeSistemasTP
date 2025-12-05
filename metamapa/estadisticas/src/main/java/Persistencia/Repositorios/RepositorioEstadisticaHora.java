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
    private RepositorioEstadisticaHora(){}
    public static RepositorioEstadisticaHora get(){
        if(instancia == null) instancia = new RepositorioEstadisticaHora();
        return instancia;
    }

    public void insert(EntityManager em, EstadisticaHora e){
        em.persist(e);
    }

    public List<EstadisticaHoraCategoria> findByCategoria(EntityManager em, long idCategoria, long idReporte){
        return em.createQuery(
                        "SELECT e FROM EstadisticaHoraCategoria e " +
                                "JOIN FETCH e.categoria " +
                                "WHERE e.categoria.id = :idCategoria " +
                                "AND e.reporte.id = :idReporte " +
                                "ORDER BY e.cantidad DESC",
                        EstadisticaHoraCategoria.class)
                .setParameter("idCategoria", idCategoria)
                .setParameter("idReporte", idReporte)
                .getResultList();
    }
}
