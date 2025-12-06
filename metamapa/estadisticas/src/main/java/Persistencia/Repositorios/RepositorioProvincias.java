package Persistencia.Repositorios;

import Modelo.Provincia;
import Persistencia.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.TypedQuery;

import java.util.List;

// RepositorioProvincias.java
public class RepositorioProvincias {
    private static RepositorioProvincias instancia;
    private RepositorioProvincias(){}

    public static RepositorioProvincias get(){
        if(instancia == null) instancia = new RepositorioProvincias();
        return instancia;
    }

    public Provincia insert(EntityManager em, Provincia provincia){
        em.persist(provincia);
        return provincia;
    }

    public Provincia saveOrGetProvincia(EntityManager em, Provincia provincia){
        List<Provincia> res = em.createQuery(
                        "SELECT p FROM Provincia p WHERE p.nombre = :nombre", Provincia.class)
                .setParameter("nombre", provincia.getNombre())
                .setMaxResults(1)
                .getResultList();
        if(!res.isEmpty()) return res.get(0);
        em.persist(provincia);
        return provincia;
    }

    public Provincia findById(EntityManager em, Long id){
        return em.find(Provincia.class, id);
    }
}
