package persistencia;

import modelo.Colecciones.Hecho;
import jakarta.persistence.EntityManager;
import jakarta.persistence.*;
import modelo.Colecciones.Fuentes.Fuente;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.NoResultException;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RepositorioHechos {

    private static RepositorioHechos instancia;


    // Constructor privado para evitar instanciación externa
    public RepositorioHechos(){
            }

    public RepositorioHechos(EntityManager em) {
        //TODO
    }

    // Metodo estático para obtener la instancia única
    public static RepositorioHechos getInstancia() {
        if (instancia == null) {
            instancia = new RepositorioHechos();
        }
        return instancia;
    }

    public void save(Hecho hecho) {
        // Se obtiene un EntityManager solo para esta operación
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(hecho);
            em.getTransaction().commit();
        } finally {
            // Se cierra el EntityManager para liberar la conexión
            em.close();
        }
    }


    public List<Hecho> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            // Se usa el EntityManager para la consulta
            return em.createQuery("FROM Hecho", Hecho.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Hecho findById(Integer id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Hecho.class, id);
        } finally {
            em.close();
        }
    }

    public Hecho obtenerPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Hecho.class, id);
        } finally {
            em.close();
        }
    }

    public boolean existeHechoConTitulo(String titulo) {
        EntityManager em = JPAUtil.getEntityManager();
        try {

            Long count = em.createQuery("SELECT COUNT(h) FROM Hecho h WHERE h.titulo = :titulo", Long.class)
                    .setParameter("titulo", titulo)
                    .getSingleResult();
            // Si el conteo es mayor a 0, significa que ya existe.
            return count > 0;
        } finally {
            em.close();
        }


    }
}
