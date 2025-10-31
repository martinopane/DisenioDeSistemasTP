package persistencia;

import java.util.ArrayList;
import static java.util.Arrays.asList;
import java.util.List;
import java.util.Optional;
import jakarta.persistence.*;

import modelo.Colecciones.Coleccion;

public class  RepositorioColecciones {
    private static RepositorioColecciones instancia;


    private RepositorioColecciones() {

    }


    public static RepositorioColecciones get() {
        if (instancia == null) {
            instancia = new RepositorioColecciones();
        }
        return instancia;
    }

    private final List<Coleccion> colecciones = new ArrayList<>();

    public List<Coleccion> getColecciones() {
        EntityManager em = JPAUtil.getEntityManager();
        try {

            return em.createQuery(
                    "SELECT DISTINCT c FROM Coleccion c LEFT JOIN FETCH c.criteriosDePertenencia",
                    Coleccion.class
            ).getResultList();
        } finally {
            em.close();
        }
    }



    /*  =====metodo que anda PROBADO HASTA AHI PERO JOYA ===
    public Optional<Coleccion> getColeccion(String handleBuscado) {
        EntityManager em = JPAUtil.getEntityManager();
        try {

            Coleccion coleccion = em.createQuery(
                            "SELECT c FROM Coleccion c LEFT JOIN FETCH c.criteriosDePertenencia WHERE c.handle = :handle",
                            Coleccion.class
                    )
                    .setParameter("handle", handleBuscado)
                    .getSingleResult();

            return Optional.of(coleccion);
        } catch (NoResultException e) {
            return Optional.empty();
        } finally {
            em.close();
        }
    }


     */

    public Optional<Coleccion> getColeccion(String handleBuscado) {
        EntityManager em = JPAUtil.getEntityManager();
        try {


            Coleccion coleccion = em.createQuery(
                            "SELECT DISTINCT c FROM Coleccion c " +
                                    "LEFT JOIN FETCH c.criteriosDePertenencia " +
                                    "WHERE c.handle = :handle",
                            Coleccion.class
                    )
                    .setParameter("handle", handleBuscado)
                    .getSingleResult();

            // Paso 2: Despertar la SEGUNDA lista (hechos) en una consulta separada
            em.createQuery(
                            "SELECT DISTINCT c FROM Coleccion c " +
                                    "LEFT JOIN FETCH c.hechos " +
                                    "WHERE c.id = :id", // Buscamos por ID ahora
                            Coleccion.class
                    )
                    .setParameter("id", coleccion.getId())
                    .getSingleResult();


            em.createQuery(
                            "SELECT DISTINCT c FROM Coleccion c " +
                                    "LEFT JOIN FETCH c.hechosConsensuados " +
                                    "WHERE c.id = :id",
                            Coleccion.class
                    )
                    .setParameter("id", coleccion.getId())
                    .getSingleResult(); // Esto fuerza la carga de 'hechosConsensuados'

            // Ahora la entidad 'coleccion' está completa (managed)
            // y tiene todas sus listas LAZY inicializadas.
            return Optional.of(coleccion);

        } catch (NoResultException e) {
            return Optional.empty(); // Ocurre si el handle no se encuentra
        } finally {
            if(em != null) {
                em.close(); // Cerramos la sesión
            }
        }

    }


    public void salvarColeccion(Coleccion coleccion) {
        EntityManager em = JPAUtil.getEntityManager();
        coleccion.completarColeccion();
        try {
            em.getTransaction().begin();
            em.merge(coleccion); // Persist es para entidades nuevas
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e; // Re-lanzar la excepción para que el controlador la vea
        } finally {
            em.close();
        }
    }



    public Coleccion agregarColeccion(Coleccion nuevaColeccion) {
        List<String> errores = new ArrayList<>();

        if (!Coleccion.esValida(nuevaColeccion, errores)) {
            throw new IllegalArgumentException("Colección inválida: " + String.join(", ", errores));
        }

        colecciones.add(nuevaColeccion);
        return nuevaColeccion;
    }

    public void actualizarColeccion(Coleccion coleccion) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(coleccion); // Merge es para actualizar entidades
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }


    public void delete(Coleccion coleccion) {
        EntityManager em = JPAUtil.getEntityManager(); //
        try {
            em.getTransaction().begin();
            // Se debe hacer 'merge' para que la entidad sea "manejada" (managed)
            // por el EntityManager antes de poder eliminarla.
            Coleccion managedColeccion = em.merge(coleccion);
            em.remove(managedColeccion);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

}