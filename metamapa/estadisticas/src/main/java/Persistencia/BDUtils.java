package Persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import org.hibernate.jpa.boot.internal.PersistenceUnitInfoDescriptor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BDUtils {

    private static final EntityManagerFactory entityManagerFactory = buildEntityManagerFactory();

    private static EntityManagerFactory buildEntityManagerFactory() {
        try {
            // Tu código para configurar la conexión, ahora en un lugar central
            Map<String, String> props = new HashMap<>();
            props.put("jakarta.persistence.jdbc.url", "jdbc:mariadb://" + System.getenv("DB_HOST") + ":" + System.getenv("DB_PORT") + "/" + System.getenv("DB_SCHEMA") + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
            props.put("jakarta.persistence.jdbc.user", System.getenv("DB_USER"));
            props.put("jakarta.persistence.jdbc.password", System.getenv("DB_PASS"));
            // Propiedades de Hibernate que también son necesarias
            props.put("hibernate.hbm2ddl.auto", "create-drop");
            props.put("hibernate.dialect", "org.hibernate.dialect.MariaDBDialect");


            // Se crea el EntityManagerFactory usando el nombre de la unidad Y el mapa de propiedades
            return Persistence.createEntityManagerFactory("estadisticas-PU", props);

        } catch (Throwable ex) {
            System.err.println("La inicialización del EntityManagerFactory falló. " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static EntityManagerFactory getEntityManagerFactory() {
        return entityManagerFactory;
    }

    public static EntityManager getEntityManager() {
        return entityManagerFactory.createEntityManager();
    }

    public static void comenzarTransaccion(EntityManager em) {
        EntityTransaction tx = em.getTransaction();
        if (!tx.isActive()) {
            tx.begin();
        }
    }

    public static void commit(EntityManager em) {
        EntityTransaction tx = em.getTransaction();
        if (tx.isActive()) {
            tx.commit();
        }
    }

    public static void rollback(EntityManager em) {
        EntityTransaction tx = em.getTransaction();
        if (tx.isActive()) {
            tx.rollback();
        }
    }

}
