package persistencia;

import modelo.Colecciones.Categoria;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import modelo.Colecciones.Categoria;

public class RepositorioCategorias {

    private static RepositorioCategorias instancia;

    private RepositorioCategorias() {

    }

    public static RepositorioCategorias getInstancia() {
        if (instancia == null) {
            instancia = new RepositorioCategorias();
        }
        return instancia;
    }



    public Map<String, Categoria> findAllAsMap() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Categoria> categorias = em.createQuery("FROM Categoria", Categoria.class).getResultList();


            return categorias.stream()
                    .collect(Collectors.toMap(Categoria::getNombre, Function.identity()));
        } finally {
            em.close();
        }
    }


    public Categoria buscarPorNombre(String nombre) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        try {
            TypedQuery<Categoria> query = entityManager.createQuery(
                    "SELECT c FROM Categoria c WHERE c.nombre = :nombre", Categoria.class);
            query.setParameter("nombre", nombre);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            entityManager.close();
        }
    }

    public List<Categoria> buscarPorNombreParcial(String nombre) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Categoria> query = em.createQuery(
                    "SELECT c FROM Categoria c WHERE LOWER(c.nombre) LIKE LOWER(:nombre)", Categoria.class);
            query.setParameter("nombre", "%" + nombre + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }


}