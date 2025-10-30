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

            nombre = "Sin Asignar";
        }

        EntityManager em = JPAUtil.getEntityManager();
        try {

            TypedQuery<Categoria> query = em.createQuery("SELECT c FROM Categoria c WHERE c.nombre = :nombre", Categoria.class);
            query.setParameter("nombre", nombre);

            Optional<Categoria> categoriaOpt = query.getResultStream().findFirst();

            if (categoriaOpt.isPresent()) {

                return categoriaOpt.get();
            } else {

                em.getTransaction().begin();



                Categoria nuevaCategoria = new Categoria();
                nuevaCategoria.setNombre(nombre);


                em.persist(nuevaCategoria);
                em.getTransaction().commit();
                return nuevaCategoria;
            }
        } finally {
            em.close();
        }
    }
}