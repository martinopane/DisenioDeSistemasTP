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

// RepositorioEstadisticaProvinciaCategoria.java
public class RepositorioEstadisticaProvinciaCategoria {
    private static RepositorioEstadisticaProvinciaCategoria instancia;
    private RepositorioEstadisticaProvinciaCategoria(){}
    public static RepositorioEstadisticaProvinciaCategoria get(){
        if(instancia == null) instancia = new RepositorioEstadisticaProvinciaCategoria();
        return instancia;
    }

    public void insert(EntityManager em, EstadisticaProvinciaCategoria e){
        em.persist(e);
    }

    public List<EstadisticaProvinciaCategoria> findByCategoria(EntityManager em, long idCategoria, long idReporte){
        return em.createQuery(
                        "SELECT e FROM EstadisticaProvinciaCategoria e " +
                                "JOIN FETCH e.provincia " +
                                "JOIN FETCH e.categoria " +
                                "JOIN FETCH e.reporte " +
                                "WHERE e.categoria.id = :idCategoria " +
                                "AND e.reporte.id = :idReporte " +
                                "ORDER BY e.cantidad DESC",
                        EstadisticaProvinciaCategoria.class)
                .setParameter("idCategoria", idCategoria)
                .setParameter("idReporte", idReporte)
                .getResultList();
    }

}
