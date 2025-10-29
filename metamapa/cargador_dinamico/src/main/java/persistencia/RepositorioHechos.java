package persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException; // Importar
import logica.Hecho;
import logica.Fuentes.Fuente;
import logica.Fuentes.TipoFuente; // Importar TipoFuente

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RepositorioHechos {

    private static RepositorioHechos instancia;

    private RepositorioHechos(){}

    public static RepositorioHechos getInstancia() {
        if (instancia == null) {
            instancia = new RepositorioHechos();
        }
        return instancia;
    }

    // Método save original (opcional, podrías quitarlo si ya no se usa)
    public void save(Hecho hecho) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(hecho); // Asume que la fuente ya está asignada y es válida
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al guardar el Hecho: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    // --- NUEVO MÉTODO ---
    public void saveConFuente(Hecho hecho, TipoFuente tipoFuente) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();

            // 1. Buscar o crear la Fuente DENTRO de esta transacción
            Fuente fuente;
            try {
                fuente = em.createQuery("FROM Fuente WHERE tipoFuente = :tipo", Fuente.class)
                        .setParameter("tipo", tipoFuente)
                        .getSingleResult();
            } catch (NoResultException e) {
                // No existe, la creamos
                fuente = new Fuente();
                fuente.setTipoFuente(tipoFuente);
                em.persist(fuente); // La persistimos aquí mismo
            }

            // 2. Asignar la fuente (ahora gestionada) al hecho
            hecho.setFuente(fuente);

            // 3. Persistir el Hecho (las cascadas se encargarán de Categoria, Ubicacion, Multimedia)
            // Asegúrate que Categoria y Ubicacion aún tengan cascade PERSIST/MERGE en Hecho.java
            if (hecho.getCategoria() != null && hecho.getCategoria().getId() == null) {
                em.persist(hecho.getCategoria()); // Persiste si es nueva
            } else if (hecho.getCategoria() != null) {
                hecho.setCategoria(em.merge(hecho.getCategoria())); // Merge si existe
            }

            if (hecho.getUbicacion() != null && hecho.getUbicacion().getId() == null) {
                em.persist(hecho.getUbicacion()); // Persiste si es nueva
            } else if (hecho.getUbicacion() != null) {
                hecho.setUbicacion(em.merge(hecho.getUbicacion())); // Merge si existe
            }

            em.persist(hecho); // Ahora persistimos el Hecho

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            // Imprime el stack trace en los logs para depuración
            e.printStackTrace();
            throw new RuntimeException("Error al guardar el Hecho con Fuente: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
    public List<Hecho> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Hecho> resultados = em.createQuery("FROM Hecho", Hecho.class).getResultList();
            return resultados != null ? resultados : new ArrayList<>();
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
            return count > 0;
        } finally {
            em.close();
        }
    }
}