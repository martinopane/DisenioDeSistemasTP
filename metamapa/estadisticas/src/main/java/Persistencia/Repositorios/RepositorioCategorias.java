package Persistencia.Repositorios;

import Modelo.*;
import Persistencia.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.List;

public class RepositorioCategorias {
    private static RepositorioCategorias instancia;
    private RepositorioCategorias(){}

    public static RepositorioCategorias get(){
        if(instancia == null) instancia = new RepositorioCategorias();
        return instancia;
    }

    public Categoria insert(EntityManager em, Categoria categoria){
        em.persist(categoria);
        return categoria;
    }

    public Categoria saveOrGetCategoria(EntityManager em, Categoria categoria){
        Categoria existente = findByNombre(em, categoria.getNombre());
        if(existente != null) return existente;
        em.persist(categoria);
        return categoria;
    }

    public Categoria findById(EntityManager em, Long id){
        return em.find(Categoria.class, id);
    }

    public Categoria findByNombre(EntityManager em, String nombre){
        List<Categoria> res = em.createQuery(
                        "SELECT c FROM Categoria c WHERE c.nombre = :nombre", Categoria.class)
                .setParameter("nombre", nombre)
                .setMaxResults(1)
                .getResultList();
        return res.isEmpty() ? null : res.get(0);
    }

    public List<Categoria> listAll(EntityManager em){
        return em.createQuery("FROM Categoria ORDER BY hechosTotales DESC", Categoria.class)
                .getResultList();
    }

    public Categoria update(EntityManager em, Categoria categoria){
        return em.merge(categoria);
    }
}
