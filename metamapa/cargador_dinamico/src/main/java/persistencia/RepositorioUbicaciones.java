package persistencia;

import logica.Ubicacion;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.Optional;

public class RepositorioUbicaciones {

    private static RepositorioUbicaciones instancia;

    private RepositorioUbicaciones() {
    }

    public static RepositorioUbicaciones getInstancia() {
        if (instancia == null) {
            instancia = new RepositorioUbicaciones();
        }
        return instancia;
    }

    /**
     * Busca una ubicación por latitud y longitud. Si no existe, la crea y la guarda.
     */
    public Ubicacion buscarONueva(Double latitud, Double longitud) {
        EntityManager em = JPAUtil.getEntityManager();
        try {

            TypedQuery<Ubicacion> query = em.createQuery(
                    "SELECT u FROM Ubicacion u WHERE u.latitud = :lat AND u.longitud = :lon", Ubicacion.class);
            query.setParameter("lat", latitud);
            query.setParameter("lon", longitud);

            Optional<Ubicacion> ubicacionOpt = query.getResultStream().findFirst();

            if (ubicacionOpt.isPresent()) {

                return ubicacionOpt.get();
            } else {

                em.getTransaction().begin();


                Ubicacion nuevaUbicacion = new Ubicacion();
                nuevaUbicacion.setLatitud(latitud);
                nuevaUbicacion.setLongitud(longitud);


                em.persist(nuevaUbicacion);
                em.getTransaction().commit();
                return nuevaUbicacion;
            }
        } finally {
            em.close();
        }
    }
}