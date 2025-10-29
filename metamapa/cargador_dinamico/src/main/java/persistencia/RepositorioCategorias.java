package persistencia;

import logica.Categoria;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

import java.util.Optional;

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

    /**
     * Busca una categoría por su nombre. Si no existe, la crea y la guarda.
     */
    public Categoria buscarONueva(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            // Manejar caso de nombre nulo o vacío, quizás devolver una categoría "Sin Asignar"
            // Por ahora, creamos una con ese nombre para evitar errores.
            nombre = "Sin Asignar";
        }

        EntityManager em = JPAUtil.getEntityManager();
        try {
            // 1. Intentar buscarla
            TypedQuery<Categoria> query = em.createQuery("SELECT c FROM Categoria c WHERE c.nombre = :nombre", Categoria.class);
            query.setParameter("nombre", nombre);

            Optional<Categoria> categoriaOpt = query.getResultStream().findFirst();

            if (categoriaOpt.isPresent()) {
                // 2. Si existe, devolverla
                return categoriaOpt.get();
            } else {
                // 3. Si no existe, crearla y guardarla
                em.getTransaction().begin();

                // --- INICIO DE LA CORRECCIÓN ---
                // Usamos el constructor vacío y luego el setter
                Categoria nuevaCategoria = new Categoria();
                nuevaCategoria.setNombre(nombre);
                // --- FIN DE LA CORRECCIÓN ---

                em.persist(nuevaCategoria);
                em.getTransaction().commit();
                return nuevaCategoria;
            }
        } finally {
            em.close();
        }
    }
}