package Persistencia.Repositorios;

import Modelo.*;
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

    public Categoria insert (Categoria categoriaEntidad) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(categoriaEntidad);
            em.getTransaction().commit();
        } catch (PersistenceException e){
            e.printStackTrace();
            System.out.println(e.getMessage());
        }

        return categoriaEntidad;
    }

    public Categoria findById (Integer id) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(Categoria.class, id);
        }
        catch (NoResultException e){
            return null;
        }
    }

    public Categoria findByName (String name) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.createQuery("FROM Categoria where nombre = :nombre", Categoria.class)
                    .setParameter("nombre",name).getSingleResult();
        }
        catch (NoResultException e){
            return null;
        }
    }

    public List<Categoria> listAll () {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            return em.createQuery("FROM Categoria", Categoria.class).getResultList();
        }
    }

    public void delete (Integer id){
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM Categoria WHERE id = :id", Categoria.class).setParameter("id", id).executeUpdate();
        }
    }

    public void update (Categoria categoriaEntidad) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.merge(categoriaEntidad);
            em.getTransaction().commit();
        }
    }
}
