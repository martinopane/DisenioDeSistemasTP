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
        EntityManager em = BDUtils.getEntityManager();
        try {
            BDUtils.comenzarTransaccion(em);
            em.persist(coleccionEntidad);
            em.getTransaction().commit();
        } catch (PersistenceException e){
            e.printStackTrace();
            System.out.println("Execpcion:" + e.getMessage());
        }
        finally {
            em.close();
        }

        return coleccionEntidad;
    }

    public Coleccion saveOrGetColeccion(Coleccion coleccion) {
        EntityManager em = BDUtils.getEntityManager();

        try{
            TypedQuery<Coleccion> query = em.createQuery(
                    "SELECT c FROM Coleccion c WHERE c.nombre = :nombre", Coleccion.class);
            query.setParameter("nombre", coleccion.getNombre());

            List<Coleccion> existentes = query.getResultList();
            if (!existentes.isEmpty()) {
                return existentes.get(0);
            }
            BDUtils.comenzarTransaccion(em);
            em.persist(coleccion);
            em.getTransaction().commit();
            return coleccion;
        } finally {
            em.close();
        }

    }

    public Coleccion findById (Integer id) {
        EntityManager em = BDUtils.getEntityManager();
        try {
            return em.find(Coleccion.class, id);
        }
        catch (NoResultException e){
            return null;
        }
        finally {
            em.close();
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
        EntityManager em = BDUtils.getEntityManager();
        try {
            BDUtils.comenzarTransaccion(em);
            List<Coleccion> colecciones = em.createQuery("FROM Coleccion", Coleccion.class).getResultList();
            if(colecciones == null){
                return new ArrayList<>();
            }
            return colecciones;
        }
        finally {
            em.close();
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
