package Persistencia.Repositorios;

import Modelo.Provincia;
import Persistencia.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class RepositorioProvincias {
    private static RepositorioProvincias instancia;

    private RepositorioProvincias() {

    }

    public static RepositorioProvincias get() {
        if (instancia == null) {
            instancia = new RepositorioProvincias();
        }
        return instancia;
    }

    public Provincia insert (Provincia provinciaEntidad) {
        EntityManager em = BDUtils.getEntityManager();
        try {
            BDUtils.comenzarTransaccion(em);
            em.persist(provinciaEntidad);
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            System.out.println(e.getMessage());
        } finally {
            em.close();
        }

        return provinciaEntidad;
    }

    public Provincia saveOrGetProvincia(Provincia provincia) {
        EntityManager em = BDUtils.getEntityManager();
        try{
            TypedQuery<Provincia> query = em.createQuery(
                    "SELECT p FROM Provincia p WHERE p.nombre = :nombre", Provincia.class);
            query.setParameter("nombre", provincia.getNombre());

            List<Provincia> existentes = query.getResultList();
            if (!existentes.isEmpty()) {
                return existentes.get(0);
            }

            BDUtils.comenzarTransaccion(em);
            em.persist(provincia);
            em.getTransaction().commit();
            return provincia;
        } finally {
            em.close();
        }


    }

    public Provincia findById (Integer id) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            return em.find(Provincia.class, id);
        }
    }

    public List<Provincia> listAll () {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            return em.createQuery("FROM Provincia ", Provincia.class).getResultList();
        }
    }

    public void delete (Integer id){
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM Provincia WHERE id = :id", Provincia.class).setParameter("id", id).executeUpdate();
        }
    }

    public void update (Provincia provinciaEntidad) {
        try (EntityManager em = BDUtils.getEntityManager()) {
            em.getTransaction().begin();
            em.merge(provinciaEntidad);
            em.getTransaction().commit();
        }
    }
}
