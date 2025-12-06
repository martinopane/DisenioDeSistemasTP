package Persistencia.Repositorios;

import Modelo.EstadisticaProvinciaCategoria;
import Modelo.EstadisticaProvinciaColeccion;
import Modelo.GeneracionEstadisticas;
import Persistencia.BDUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import java.util.List;

// RepositorioEstadisticaProvinciaColeccion.java
public class RepositorioEstadisticaProvinciaColeccion {
    private static RepositorioEstadisticaProvinciaColeccion instancia;
    private RepositorioEstadisticaProvinciaColeccion(){}
    public static RepositorioEstadisticaProvinciaColeccion get(){
        if(instancia == null) instancia = new RepositorioEstadisticaProvinciaColeccion();
        return instancia;
    }

    public void insert(EntityManager em, EstadisticaProvinciaColeccion e){
        em.persist(e);
    }

    public List<EstadisticaProvinciaColeccion> findByColeccion(EntityManager em, long idColeccion, long idReporte){
        return em.createQuery(
                        "SELECT e FROM EstadisticaProvinciaColeccion e WHERE e.coleccion.id = :idColeccion AND e.reporte.id = :idReporte ORDER BY e.cantidad DESC",
                        EstadisticaProvinciaColeccion.class)
                .setParameter("idColeccion", idColeccion)
                .setParameter("idReporte", idReporte)
                .getResultList();
    }
}
