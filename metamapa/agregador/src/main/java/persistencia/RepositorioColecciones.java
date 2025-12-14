package persistencia;

import java.util.ArrayList;
import static java.util.Arrays.asList;
import java.util.List;
import java.util.Optional;
import jakarta.persistence.*;

import modelo.Colecciones.Coleccion;

//imports para filtros de colecciones en la busqueda :
import modelo.Colecciones.Hecho;
import java.time.LocalDate;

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
            Coleccion coleccionPersistida = em.merge(coleccion);
            if (coleccion.getHechos() != null) {
                for (Hecho h : coleccion.getHechos()) {
                    // Buscamos el hecho gestionado en la sesión actual
                    Hecho hechoManaged = em.find(Hecho.class, h.getId());
                    if (hechoManaged != null) {
                        // Añadimos la colección persistida a la lista del hecho
                        hechoManaged.getColecciones().add(coleccionPersistida);
                        // Al estar managed, Hibernate detectará el cambio al hacer commit
                    }
                }
            }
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

    /*
    public List<Hecho> buscarHechosDeColeccionConFiltros(String handleColeccion,
                                                         String categoriaNombre,
                                                         LocalDate fechaReporteDesde,
                                                         LocalDate fechaReporteHasta,
                                                         LocalDate fechaAcontecimientoDesde,
                                                         LocalDate fechaAcontecimientoHasta,
                                                         Double latitud,
                                                         Double longitud) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            // Hacemos JOIN desde Coleccion hacia sus hechos ('c.hechos')
            // Nota: Si en tu lógica de negocio prefieres mostrar solo los 'consensuados',
            // cambia 'JOIN c.hechos h' por 'JOIN c.hechosConsensuados h'
            StringBuilder jpql = new StringBuilder("SELECT h FROM Coleccion c JOIN c.hechos h ");

            // Traemos las relaciones del Hecho para evitar LazyInitializationException
            jpql.append("LEFT JOIN FETCH h.categoria ");
            jpql.append("LEFT JOIN FETCH h.ubicacion ");

            // Filtro principal: La colección específica
            jpql.append("WHERE c.handle = :handle ");
            jpql.append("AND h.visible = true "); // Asumimos que solo queremos hechos visibles

            // --- Filtros Dinámicos (aplicados sobre el alias 'h' del Hecho) ---

            if (categoriaNombre != null && !categoriaNombre.isEmpty()) {
                jpql.append("AND h.categoria.nombre = :categoria ");
            }
            if (fechaReporteDesde != null) {
                jpql.append("AND h.fechaCarga >= :fechaReporteDesde ");
            }
            if (fechaReporteHasta != null) {
                jpql.append("AND h.fechaCarga <= :fechaReporteHasta ");
            }
            if (fechaAcontecimientoDesde != null) {
                jpql.append("AND h.fechaHecho >= :fechaAcontecimientoDesde ");
            }
            if (fechaAcontecimientoHasta != null) {
                jpql.append("AND h.fechaHecho <= :fechaAcontecimientoHasta ");
            }
            if (latitud != null) {
                jpql.append("AND h.ubicacion.latitud = :latitud ");
            }
            if (longitud != null) {
                jpql.append("AND h.ubicacion.longitud = :longitud ");
            }

            // Ordenamiento
            jpql.append("ORDER BY h.fechaCarga DESC");

            TypedQuery<Hecho> query = em.createQuery(jpql.toString(), Hecho.class);

            // --- Seteo de Parámetros ---

            query.setParameter("handle", handleColeccion);

            if (categoriaNombre != null && !categoriaNombre.isEmpty()) {
                query.setParameter("categoria", categoriaNombre);
            }
            if (fechaReporteDesde != null) {
                query.setParameter("fechaReporteDesde", fechaReporteDesde);
            }
            if (fechaReporteHasta != null) {
                query.setParameter("fechaReporteHasta", fechaReporteHasta);
            }
            if (fechaAcontecimientoDesde != null) {
                query.setParameter("fechaAcontecimientoDesde", fechaAcontecimientoDesde);
            }
            if (fechaAcontecimientoHasta != null) {
                query.setParameter("fechaAcontecimientoHasta", fechaAcontecimientoHasta);
            }
            if (latitud != null) {
                query.setParameter("latitud", latitud);
            }
            if (longitud != null) {
                query.setParameter("longitud", longitud);
            }

            return query.getResultList();

        } finally {
            em.close();
        }
    }

     */


}