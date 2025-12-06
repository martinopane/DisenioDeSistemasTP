package Persistencia.Repositorios;

import Modelo.*;
import Persistencia.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.TypedQuery;

import java.util.List;

// RepositorioEstadisticasSolicitudes.java
public class RepositorioEstadisticasSolicitudes {
    private static RepositorioEstadisticasSolicitudes instancia;
    private RepositorioEstadisticasSolicitudes(){}
    public static RepositorioEstadisticasSolicitudes get(){
        if(instancia == null) instancia = new RepositorioEstadisticasSolicitudes();
        return instancia;
    }

    public void insert(EntityManager em, EstadisticaSolicitudes e){
        em.persist(e);
    }

    public EstadisticaSolicitudes getLastEstadistica(EntityManager em, Long idReporte){
        List<EstadisticaSolicitudes> res = em.createQuery(
                        "SELECT e FROM EstadisticaSolicitudes e WHERE e.reporte.id = :idReporte", EstadisticaSolicitudes.class)
                .setParameter("idReporte", idReporte)
                .setMaxResults(1)
                .getResultList();
        return res.isEmpty() ? null : res.get(0);
    }

    public EstadisticaSolicitudes update(EntityManager em, EstadisticaSolicitudes e){
        return em.merge(e);
    }
}
