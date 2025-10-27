package persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import modelo.Colecciones.Categoria;

public class RepositorioCategorias {
    private final EntityManager entityManager;

    public RepositorioCategorias(EntityManager entityManager) {
        this.entityManager = entityManager;
}

    public Categoria buscarPorNombre(String nombre) {
        try {
            TypedQuery<Categoria> query = entityManager.createQuery(
                    "SELECT c FROM Categoria c WHERE c.nombre = :nombre", Categoria.class);
            query.setParameter("nombre", nombre);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null; // No encontrada
        }
    }
}
