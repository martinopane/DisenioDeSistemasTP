package Persistencia.Repositorios;


import Persistencia.*;
import jakarta.persistence.EntityManager;

import java.util.List;

public class RepositorioColecciones {
    private static RepositorioColecciones instancia;

    private RepositorioColecciones() {

    }

    public static RepositorioColecciones get() {
        if (instancia == null) {
            instancia = new RepositorioColecciones();
        }
        return instancia;
    }

    public void insert (Coleccion coleccion) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(coleccion);
            em.getTransaction().commit();
        }
    }

    public Coleccion findById (Integer id) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(Coleccion.class, id);
        }
    }

    public List<Coleccion> listAll () {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            return em.createQuery("FROM Coleccion", Coleccion.class).getResultList();
        }
    }

    public void delete (Integer id){
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM Coleccion WHERE id = :id", Coleccion.class).setParameter("id", id).executeUpdate();
        }
    }
}
