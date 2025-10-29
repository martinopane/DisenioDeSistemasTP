package persistencia;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import modelo.Colecciones.Ubicacion;



    public class RepositorioUbicaciones {
        private final EntityManager entityManager;

        public RepositorioUbicaciones(EntityManager entityManager) {
            this.entityManager = entityManager;
        }

        /**
         * Busca una ubicación existente basada en sus campos normalizados.
         * Se asume que los parámetros ya vienen normalizados (ej. mayúsculas y sinónimos resueltos).
         */
        public Ubicacion buscarPorUbicacionEstandarizada(String pais, String ciudad, String localidad) {
            try {
                TypedQuery<Ubicacion> query = entityManager.createQuery(
                        "SELECT u FROM Ubicacion u WHERE u.pais = :pais AND u.ciudad = :ciudad AND u.localidad = :localidad", Ubicacion.class);

                query.setParameter("pais", pais);
                query.setParameter("ciudad", ciudad);
                query.setParameter("localidad", localidad);

                return query.getSingleResult();
            } catch (NoResultException e) {
                return null; // No encontrada
            }
        }
    }

