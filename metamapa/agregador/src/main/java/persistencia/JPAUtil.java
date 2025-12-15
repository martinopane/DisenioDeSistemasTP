package persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.HashMap;
import java.util.Map;

public class JPAUtil {
    private static final EntityManagerFactory entityManagerFactory = buildEntityManagerFactory();

    private static EntityManagerFactory buildEntityManagerFactory() {
        try {
            Map<String, String> props = new HashMap<>();


            String dbUrl = "jdbc:mariadb://" + System.getenv("DB_HOST") + ":" + System.getenv("DB_PORT") + "/" + System.getenv("DB_SCHEMA")
                    + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"

                    + "&connectTimeout=10000&socketTimeout=10000";

            props.put("jakarta.persistence.jdbc.url", dbUrl);
            props.put("jakarta.persistence.jdbc.user", System.getenv("DB_USER"));
            props.put("jakarta.persistence.jdbc.password", System.getenv("DB_PASS"));

            props.put("hibernate.hbm2ddl.auto", "validate"); // "update" para desarrollo, "validate" para prod
            props.put("hibernate.dialect", "org.hibernate.dialect.MariaDBDialect");
            props.put("hibernate.show_sql", "true");
            props.put("hibernate.format_sql", "true");
            props.put("hibernate.connection.provider_class", "org.hibernate.hikaricp.internal.HikariCPConnectionProvider");
            props.put("hibernate.hikari.maximumPoolSize", "10");
            props.put("hibernate.hikari.minimumIdle", "2");
            props.put("hibernate.hikari.maxLifetime", "600000"); // 10 minutos (600000 ms)
            props.put("hibernate.hikari.connectionTimeout", "20000");
            props.put("hibernate.hikari.idleTimeout", "300000");
            props.put("hibernate.hikari.keepaliveTime", "30000");

            return Persistence.createEntityManagerFactory("agregador-PU", props);

        } catch (Throwable ex) {
            System.err.println("❌ La inicialización del EntityManagerFactory falló: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static EntityManagerFactory getEntityManagerFactory() {
        return entityManagerFactory;
    }

    public static EntityManager getEntityManager() {
        return entityManagerFactory.createEntityManager();
    }


    public static void close() {
        if (entityManagerFactory != null && entityManagerFactory.isOpen()) {
            entityManagerFactory.close();
        }
    }
}

