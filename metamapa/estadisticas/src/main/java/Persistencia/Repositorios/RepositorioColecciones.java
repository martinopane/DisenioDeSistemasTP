package Persistencia.Repositorios;


import Modelo.Categoria;
import Modelo.Coleccion;
import Persistencia.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.List;

// RepositorioColecciones.java
public class RepositorioColecciones {
    private static RepositorioColecciones instancia;
    private RepositorioColecciones(){}

    public static RepositorioColecciones get(){
        if(instancia == null) instancia = new RepositorioColecciones();
        return instancia;
    }

    public Coleccion insert(EntityManager em, Coleccion coleccion){
        em.persist(coleccion);
        return coleccion;
    }

    public Coleccion findById(EntityManager em, Long id){
        return em.find(Coleccion.class, id);
    }

    public List<Coleccion> listAll(EntityManager em){
        return em.createQuery("FROM Coleccion", Coleccion.class).getResultList();
    }
}
