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

    private RepositorioCategorias() {

    }

    public static RepositorioCategorias get() {
        if (instancia == null) {
            instancia = new RepositorioCategorias();
        }
        return instancia;
    }

    public Categoria insert (Categoria categoriaEntidad) {
        EntityManager em = BDUtils.getEntityManager();
        try {
            BDUtils.comenzarTransaccion(em);
            em.persist(categoriaEntidad);
            em.getTransaction().commit();
        } catch (PersistenceException e){
            e.printStackTrace();
            System.out.println(e.getMessage());
        }
        finally {
            em.close();
        }

        return categoriaEntidad;
    }

    public Categoria saveOrGetCategoria(Categoria categoria) {
        EntityManager em = BDUtils.getEntityManager();
        try {
            TypedQuery<Categoria> query = em.createQuery(
                    "SELECT c FROM Categoria c WHERE c.nombre = :nombre", Categoria.class);
            query.setParameter("nombre", categoria.getNombre());

            List<Categoria> existentes = query.getResultList();
            if (!existentes.isEmpty()) {
                return existentes.get(0);
            }
            BDUtils.comenzarTransaccion(em);
            em.persist(categoria);
            em.getTransaction().commit();
            return categoria;
        } finally {
            em.close();
        }
    }

    public Categoria findById(Integer id) {
        EntityManager em = BDUtils.getEntityManager();
        try {
            return em.find(Categoria.class, id);
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    public List<Categoria> listAll () {
        EntityManager em = BDUtils.getEntityManager();
        try {
            BDUtils.comenzarTransaccion(em);
            List<Categoria> categorias = em.createQuery("FROM Categoria ORDER BY hechosTotales desc", Categoria.class).getResultList();
            if(categorias == null){
                return new ArrayList<>();
            }
            return categorias;
        }
        finally {
            em.close();
        }
    }

    public void update (Categoria categoriaEntidad) {
        EntityManager em = BDUtils.getEntityManager();
        try {
            BDUtils.comenzarTransaccion(em);
            em.merge(categoriaEntidad);
            em.getTransaction().commit();
        }
        finally {
            em.close();
        }
    }
}
