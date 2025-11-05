package Persistencia.Repositorios;


import Modelo.Coleccion;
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

    public Coleccion insert (Coleccion coleccionEntidad) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(coleccionEntidad);
            em.getTransaction().commit();
        } catch (PersistenceException e){
            e.printStackTrace();
            System.out.println("Execpcion:" + e.getMessage());
        }

        return coleccionEntidad;
    }

    public Coleccion findById (Integer id) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(Coleccion.class, id);
        }
        catch (NoResultException e){
            return null;
        }
    }

    public Coleccion findByHandle (String handle) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(Coleccion.class, handle);
        }
        catch (NoResultException e){
            return null;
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

    public void update (Coleccion coleccionEntidad) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.merge(coleccionEntidad);
            em.getTransaction().commit();
        }
    }
}
