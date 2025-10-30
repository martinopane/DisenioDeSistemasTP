package Persistencia.Repositorios;


import Persistencia.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceException;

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

    public ColeccionEntidad insert (ColeccionEntidad coleccionEntidad) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(coleccionEntidad);
            em.getTransaction().commit();
        } catch (PersistenceException e){
            System.out.println("Ya existe una coleccion con ese handle");
        }

        return coleccionEntidad;
    }

    public ColeccionEntidad findById (Integer id) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(ColeccionEntidad.class, id);
        }
        catch (NoResultException e){
            return null;
        }
    }

    public ColeccionEntidad findByHandle (String handle) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(ColeccionEntidad.class, handle);
        }
        catch (NoResultException e){
            return null;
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

    public void update (ColeccionEntidad coleccionEntidad) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.merge(coleccionEntidad);
            em.getTransaction().commit();
        }
    }
}
