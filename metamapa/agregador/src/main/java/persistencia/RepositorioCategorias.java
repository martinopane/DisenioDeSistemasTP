package persistencia;

import modelo.Colecciones.Categoria;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RepositorioCategorias {

    private static RepositorioCategorias instancia;

    private RepositorioCategorias() {}

    public static RepositorioCategorias getInstancia() {
        if (instancia == null) {
            instancia = new RepositorioCategorias();
        }
        return instancia;
    }

    /**
     * Obtiene todas las categorías y las devuelve en un Map
     * donde la clave es el nombre de la categoría.
     * @return Un Map<String, Categoria>
     */
    public Map<String, Categoria> findAllAsMap() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Categoria> categorias = em.createQuery("FROM Categoria", Categoria.class).getResultList();

            // Convierte la lista en un mapa para búsqueda rápida O(1)
            return categorias.stream()
                    .collect(Collectors.toMap(Categoria::getNombre, Function.identity()));
        } finally {
            em.close();
        }
    }


}