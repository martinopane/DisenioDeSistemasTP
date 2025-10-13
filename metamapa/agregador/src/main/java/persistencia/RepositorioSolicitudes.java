package persistencia;

import jakarta.persistence.EntityManager;
import modelo.Colecciones.Coleccion;
import modelo.Colecciones.Hecho;
import modelo.SolicitudEliminacion.SolicitudEliminacion;

import java.time.LocalDate;
import java.util.*;

import modelo.SolicitudEliminacion.EstadoPendiente;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.NoResultException;
import static java.util.Arrays.asList;

public class RepositorioSolicitudes {

    private static RepositorioSolicitudes instancia;
    private final EntityManagerFactory emf;
    private EntityManager entityManager;

    // Constructor privado para evitar instanciación externa
    private RepositorioSolicitudes() {

        Map<String, String> props = new HashMap<>();
        props.put("jakarta.persistence.jdbc.url", "jdbc:mysql://" + System.getenv("DB_HOST") + ":" + System.getenv("DB_PORT") + "/" + System.getenv("DB_SCHEMA") + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
        props.put("jakarta.persistence.jdbc.user", System.getenv("DB_USER"));
        props.put("jakarta.persistence.jdbc.password", System.getenv("DB_PASS"));

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("agregador-PU", props);
        this.entityManager = emf.createEntityManager();
        this.emf = emf;
    }


    public static RepositorioSolicitudes getSolicitudInstancia() {
        if (instancia == null) {
            instancia = new RepositorioSolicitudes();
        }
        return instancia;
    }

    public SolicitudEliminacion obtenerPorId(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(SolicitudEliminacion.class, id);
        } finally {
            em.close();
        }
    }

    public void guardar(SolicitudEliminacion solicitud) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(solicitud);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public void actualizar(SolicitudEliminacion solicitud) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(solicitud);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }


    public List<SolicitudEliminacion> obtenerPorHecho(Hecho hecho) {
        EntityManager em = emf.createEntityManager();
        try {

            String query = "FROM SolicitudEliminacion s WHERE s.hecho = :hecho";
            return em.createQuery(query, SolicitudEliminacion.class)
                    .setParameter("hecho", hecho)
                    .getResultList();
        } finally {
            em.close();

        }


    /*
    private final List<SolicitudEliminacion> solicitudes = new ArrayList<>();

    public List<SolicitudEliminacion> getSolicitudes() {

    }

    public Optional<SolicitudEliminacion> getSolicitud(Integer idBuscado) {
        return this.getSolicitudes().stream()
                .filter(c -> c.getId().equals(idBuscado))
                .findFirst();
        // Implementación alternativa sin Optional:
        /*
        for (SolicitudEliminacion solicitud : getSolicitudes()) {
            if (SolicitudEliminacion.getIdentificador().equals(id)) {
                return solicitud;
            }
        }
        return null; // o lanzar una excepción si no se encuentra

    }

*/

        }
    }
