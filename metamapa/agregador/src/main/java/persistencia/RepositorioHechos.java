package persistencia;

import modelo.Colecciones.Hecho;
import jakarta.persistence.EntityManager;
import jakarta.persistence.*;
import modelo.Colecciones.Fuentes.Fuente;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.NoResultException;
import presentacion.Api.publica.HechoParaMapaDTO; // ¡Importa el DTO!
import java.util.List;


import java.util.*;

public class RepositorioHechos {

    private static RepositorioHechos instancia;


    // Constructor privado para evitar instanciación externa
    private RepositorioHechos(){
            }

    // Metodo estático para obtener la instancia única
    public static RepositorioHechos getInstancia() {
        if (instancia == null) {
            instancia = new RepositorioHechos();
        }
        return instancia;
    }

    public void save(Hecho hecho) {

        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(hecho);
            em.getTransaction().commit();
        } finally {

            em.close();
        }
    }
    // Dentro de la clase RepositorioHechos ...





    /**
     * Obtiene solo los datos necesarios para el mapa de forma eficiente.
     */
    public List<HechoParaMapaDTO> obtenerHechosParaMapa() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            // Esta consulta HQL construye el DTO directamente en la base de datos
            // Es muchísimo más rápida que findAll()
            String hql = "SELECT new presentacion.Api.publica.HechoParaMapaDTO(h.titulo, h.ubicacion.latitud, h.ubicacion.longitud) " +
                    "FROM Hecho h WHERE h.ubicacion.latitud IS NOT NULL AND h.ubicacion.longitud IS NOT NULL";

            return em.createQuery(hql, HechoParaMapaDTO.class)

                    .setMaxResults(10).getResultList();

        } finally {
            em.close();
        }
    }
    public List<Hecho> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {

            return em.createQuery(
                    "SELECT h FROM Hecho h JOIN FETCH h.categoria JOIN FETCH h.ubicacion",
                    Hecho.class
            ).setMaxResults(10).getResultList();

        } finally {
            em.close();
        }
    }



/* POSIBLE ERROR LOOP HINBBERNATE AGREGADOR
    public List<Hecho> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Hecho> resultados = em.createQuery("FROM Hecho", Hecho.class).getResultList();
            return resultados != null ? resultados : new ArrayList<>();
        } finally {
            em.close();
        }
    }

 */

    /**
     * Obtiene todos los títulos de los hechos existentes en la base de datos.
     * Se usa para optimizar la carga masiva, evitando N+1 consultas.
     * @return Un Set<String> con todos los títulos.
     */
    public Set<String> findAllTitulos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<String> titulos = em.createQuery("SELECT h.titulo FROM Hecho h", String.class)
                    .getResultList();

            return new HashSet<>(titulos);
        } finally {
            em.close();
        }
    }

    public Optional<Hecho> findById(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Hecho hecho = em.find(Hecho.class, id);
            return Optional.ofNullable(hecho);
        } finally {
            em.close();
        }
    }

    public long count() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT COUNT(h) FROM Hecho h", Long.class)
                    .getSingleResult();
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
