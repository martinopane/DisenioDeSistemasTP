package persistencia;

import modelo.Colecciones.Fuentes.TipoFuente;
import modelo.Colecciones.Hecho;
import jakarta.persistence.EntityManager;
import jakarta.persistence.*;
import modelo.Colecciones.Fuentes.Fuente;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.NoResultException;
import modelo.Colecciones.Origen;
import presentacion.Api.publica.HechoParaMapaDTO;

import java.time.LocalDate;
import java.util.List;


import java.util.*;

public class RepositorioHechos {

    private static RepositorioHechos instancia;


    private RepositorioHechos(){
    }

    public void agregarHecho(Hecho hecho) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(hecho);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public List<Hecho> buscarPorContribuyente(Long idContribuyente) {
        EntityManager em = JPAUtil.getEntityManager();
        try {

            System.out.println("🕵️ [RepositorioHechos] Buscando aportes para Contribuyente ID: " + idContribuyente);


            String jpql = "SELECT h FROM Hecho h " +
                    "LEFT JOIN FETCH h.categoria " +
                    "LEFT JOIN FETCH h.ubicacion " +
                    "WHERE h.contribuyente.id = :id " +
                    "ORDER BY h.fechaCarga DESC";

            TypedQuery<Hecho> query = em.createQuery(jpql, Hecho.class);
            query.setParameter("id", idContribuyente);

            List<Hecho> resultados = query.getResultList();
            System.out.println("✅ [RepositorioHechos] Se encontraron " + resultados.size() + " hechos.");

            return resultados;
        } finally {
            em.close();
        }
    }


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


            em.merge(hecho);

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

    public List<HechoParaMapaDTO> obtenerHechosParaMapa() {
        EntityManager em = JPAUtil.getEntityManager();
        try {

            String hql = "SELECT new presentacion.Api.publica.HechoParaMapaDTO(h.titulo, h.ubicacion.latitud, h.ubicacion.longitud) " +
                    "FROM Hecho h WHERE h.visible = true AND h.ubicacion.latitud IS NOT NULL AND h.ubicacion.longitud IS NOT NULL";

            return em.createQuery(hql, HechoParaMapaDTO.class)

                    .getResultList();

        } finally {
            em.close();
        }
    }

    public List<Hecho> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT h FROM Hecho h JOIN FETCH h.categoria JOIN FETCH h.ubicacion WHERE h.visible = true",
                    Hecho.class
            ).getResultList();

        } finally {
            em.close();
        }
    }


    public Set<String> findAllTitulos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<String> titulos = em.createQuery("SELECT h.titulo FROM Hecho h WHERE h.visible = true", String.class)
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

            String jpql = "SELECT h FROM Hecho h " +
                    "LEFT JOIN FETCH h.categoria " +
                    "LEFT JOIN FETCH h.ubicacion " +
                    "LEFT JOIN FETCH h.contenidosMultimedia " + // Traemos también las fotos por si las dudas
                    "WHERE h.id = :id";

            TypedQuery<Hecho> query = em.createQuery(jpql, Hecho.class);
            query.setParameter("id", id);

            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    public List<Hecho> buscarPorTextoLibre(String texto) {

        if (texto == null || texto.trim().isEmpty()) {
            return findAll();
        }

        EntityManager em = JPAUtil.getEntityManager();

        try {

            if (texto == null || texto.trim().isEmpty()) {

                return findAll();
            }


            String consulta = "SELECT h FROM Hecho h " +
                    "JOIN FETCH h.categoria " +
                    "JOIN FETCH h.ubicacion " +
                    "WHERE h.visible = true " +
                    "AND (LOWER(h.titulo) LIKE LOWER(:textoBusqueda) " +
                    "OR LOWER(h.descripcion) LIKE LOWER(:textoBusqueda))";

            TypedQuery<Hecho> query = em.createQuery(consulta, Hecho.class);
            query.setParameter("textoBusqueda", "%" + texto + "%");

            return query.getResultList();

        } finally {

            if (em != null) {
                em.close();
            }
        }
    }

    public boolean existeHechoConTitulo(String titulo) {
        EntityManager em = JPAUtil.getEntityManager();
        try {

            Long count = em.createQuery("SELECT COUNT(h) FROM Hecho h WHERE h.titulo = :titulo AND h.visible = true", Long.class)
                    .setParameter("titulo", titulo)
                    .getSingleResult();

            return count > 0;
        } finally {
            em.close();
        }


    }

    public List<Hecho> buscarPendientes() {
        EntityManager em = JPAUtil.getEntityManager();
        try {

            String jpql = "SELECT h FROM Hecho h " +
                    "LEFT JOIN FETCH h.categoria " +
                    "LEFT JOIN FETCH h.ubicacion " +
                    "WHERE h.estado = :estado " +
                    "ORDER BY h.fechaCarga ASC"; // Los más viejos primero

            TypedQuery<Hecho> query = em.createQuery(jpql, Hecho.class);
            query.setParameter("estado", modelo.Colecciones.EstadoHecho.PENDIENTE);

            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public List<Hecho> buscarPaginados(int pagina, int tamanio) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            int offset = (pagina - 1) * tamanio;


            String jpql = "SELECT h FROM Hecho h " +
                    "LEFT JOIN FETCH h.categoria " +
                    "LEFT JOIN FETCH h.ubicacion " +
                    "WHERE h.visible = true " +
                    "ORDER BY h.fechaCarga DESC, h.id DESC";

            return em.createQuery(jpql, Hecho.class)
                    .setFirstResult(offset)
                    .setMaxResults(tamanio)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public List<Hecho> buscarConFiltros(String categoriaNombre,
                                        LocalDate fechaReporteDesde,
                                        LocalDate fechaReporteHasta,
                                        LocalDate fechaAcontecimientoDesde,
                                        LocalDate fechaAcontecimientoHasta,
                                        Double latitud,
                                        Double longitud,
                                        String provincia,
                                        TipoFuente tipoFuente,
                                        Origen  origen,
                                        Boolean esAnonimo
    ) {

        EntityManager em = JPAUtil.getEntityManager();
        try {
            StringBuilder jpql = new StringBuilder("SELECT h FROM Hecho h ");
            jpql.append("LEFT JOIN FETCH h.categoria ");
            jpql.append("LEFT JOIN FETCH h.ubicacion ");
            jpql.append("LEFT JOIN FETCH h.contribuyente ");
            jpql.append("LEFT JOIN FETCH h.fuente ");
            jpql.append("WHERE h.visible = true ");


            if (categoriaNombre != null && !categoriaNombre.isEmpty()) jpql.append("AND h.categoria.nombre = :categoria ");
            if (fechaReporteDesde != null) jpql.append("AND h.fechaCarga >= :fechaReporteDesde ");
            if (fechaReporteHasta != null) jpql.append("AND h.fechaCarga <= :fechaReporteHasta ");
            if (fechaAcontecimientoDesde != null) jpql.append("AND h.fechaHecho >= :fechaAcontecimientoDesde ");
            if (fechaAcontecimientoHasta != null) jpql.append("AND h.fechaHecho <= :fechaAcontecimientoHasta ");
            if (latitud != null) jpql.append("AND h.ubicacion.latitud = :latitud ");
            if (longitud != null) jpql.append("AND h.ubicacion.longitud = :longitud ");
            if (provincia != null && !provincia.trim().isEmpty()) jpql.append("AND LOWER(h.ubicacion.provincia) LIKE LOWER(:provincia) ");


            if (origen != null) {
                jpql.append("AND h.origen = :origen ");
            }


            if (tipoFuente != null) {
                jpql.append("AND (h.fuente.tipoFuente = :tipoFuente ");
                // Compatibilidad: Si busca datasets, incluimos también los que tienen Origen=DATASET
                if (tipoFuente == TipoFuente.ESTATICA) {
                    jpql.append("OR h.origen = 'DATASET' ");
                }
                jpql.append(") ");
            }


            if (esAnonimo != null) {
                jpql.append("AND h.anonimo = :esAnonimo ");
            }

            jpql.append("ORDER BY h.fechaCarga DESC");

            TypedQuery<Hecho> query = em.createQuery(jpql.toString(), Hecho.class);


            if (categoriaNombre != null && !categoriaNombre.isEmpty()) query.setParameter("categoria", categoriaNombre);
            if (fechaReporteDesde != null) query.setParameter("fechaReporteDesde", fechaReporteDesde);
            if (fechaReporteHasta != null) query.setParameter("fechaReporteHasta", fechaReporteHasta);
            if (fechaAcontecimientoDesde != null) query.setParameter("fechaAcontecimientoDesde", fechaAcontecimientoDesde);
            if (fechaAcontecimientoHasta != null) query.setParameter("fechaAcontecimientoHasta", fechaAcontecimientoHasta);
            if (latitud != null) query.setParameter("latitud", latitud);
            if (longitud != null) query.setParameter("longitud", longitud);
            if (provincia != null && !provincia.trim().isEmpty()) query.setParameter("provincia", "%" + provincia + "%");

            if (origen != null) query.setParameter("origen", origen);
            if (tipoFuente != null) query.setParameter("tipoFuente", tipoFuente);
            if (esAnonimo != null) query.setParameter("esAnonimo", esAnonimo);

            return query.getResultList();

        } finally {
            em.close();
        }
    }

}
