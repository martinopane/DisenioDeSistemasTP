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

    public void insert (ColeccionEntidad coleccionEntidad) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(coleccionEntidad);
            em.getTransaction().commit();
        }
    }

    public ColeccionEntidad findById (Integer id) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(ColeccionEntidad.class, id);
        }
    }

    public List<ColeccionEntidad> listAll () {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            return em.createQuery("FROM ColeccionEntidad", ColeccionEntidad.class).getResultList();
        }
    }

    public void delete (Integer id){
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM ColeccionEntidad WHERE id = :id", ColeccionEntidad.class).setParameter("id", id).executeUpdate();
        }
    }
}
