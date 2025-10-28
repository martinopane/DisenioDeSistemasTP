package Persistencia.Repositorios;

import Persistencia.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceException;

import java.util.List;

public class RepositorioCategorias {
    private static RepositorioCategorias instancia;

    private RepositorioCategorias() {

    }

    public static RepositorioCategorias get() {
        if (instancia == null) {
            instancia = new RepositorioCategorias();
        }
        return instancia;
    }

    public CategoriaEntidad insert (CategoriaEntidad categoriaEntidad) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(categoriaEntidad);
            em.getTransaction().commit();
        } catch (PersistenceException e){
            System.out.println("Ya existe una categoría con ese nombre");
        }

        return categoriaEntidad;
    }

    public CategoriaEntidad findById (Integer id) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(CategoriaEntidad.class, id);
        }
        catch (NoResultException e){
            return null;
        }
    }

    public CategoriaEntidad findByName (String name) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(CategoriaEntidad.class, name);
        }
        catch (NoResultException e){
            return null;
        }
    }

    public List<CategoriaEntidad> listAll () {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            return em.createQuery("FROM CategoriaEntidad", CategoriaEntidad.class).getResultList();
        }
    }

    public void delete (Integer id){
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM CategoriaEntidad WHERE id = :id", CategoriaEntidad.class).setParameter("id", id).executeUpdate();
        }
    }

    public void update (CategoriaEntidad categoriaEntidad) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.merge(categoriaEntidad);
            em.getTransaction().commit();
        }
    }
}
