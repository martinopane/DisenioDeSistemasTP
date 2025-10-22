package Persistencia.Repositorios;

import Persistencia.*;
import jakarta.persistence.EntityManager;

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

    public void insert (Categoria categoria) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(categoria);
            em.getTransaction().commit();
        }
    }

    public Categoria findById (Integer id) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(Categoria.class, id);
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
}
