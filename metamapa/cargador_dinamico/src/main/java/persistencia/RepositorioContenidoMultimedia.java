package persistencia;

import logica.ContenidoMultimedia;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

public class RepositorioContenidoMultimedia {

    protected EntityManager em;

    public RepositorioContenidoMultimedia() {
        this.em = JPAUtil.getEntityManager();
    }

    public ContenidoMultimedia findById(Long id) {
        try {
            return em.find(ContenidoMultimedia.class, id);
        } catch (NoResultException e) {
            return null;
        }
    }
}