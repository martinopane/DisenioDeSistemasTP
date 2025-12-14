package persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.HashMap;
import java.util.Map;

public class  JPAUtil {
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

            props.put("hibernate.hbm2ddl.auto", "validate");
            props.put("hibernate.dialect", "org.hibernate.dialect.MariaDBDialect");

            // 2. Configuración de Pool de Conexiones (HikariCP recomendado si tienes la dependencia, sino C3P0 o default robusto)
            // Esto asegura que las conexiones se reutilicen y no se agoten.
            props.put("hibernate.connection.provider_class", "org.hibernate.hikaricp.internal.HikariCPConnectionProvider");
            props.put("hibernate.hikari.maximumPoolSize", "10");
            props.put("hibernate.hikari.idleTimeout", "30000");
            props.put("hibernate.hikari.connectionTimeout", "20000");

            // Logging para depuración
            props.put("hibernate.show_sql", "true");
            props.put("hibernate.format_sql", "true");

            return Persistence.createEntityManagerFactory("agregador-PU", props);

        } catch (Throwable ex) {
            System.err.println("La inicialización del EntityManagerFactory falló. " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    /*

    //ESTO ESTABA ANTES
    private static EntityManagerFactory buildEntityManagerFactory() {
        try {

            Map<String, String> props = new HashMap<>();
            props.put("jakarta.persistence.jdbc.url", "jdbc:mariadb://" + System.getenv("DB_HOST") + ":" + System.getenv("DB_PORT") + "/" + System.getenv("DB_SCHEMA") + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
            props.put("jakarta.persistence.jdbc.user", System.getenv("DB_USER"));
            props.put("jakarta.persistence.jdbc.password", System.getenv("DB_PASS"));

            props.put("hibernate.hbm2ddl.auto", "validate");
            props.put("hibernate.dialect", "org.hibernate.dialect.MariaDBDialect");

            // Se crea el EntityManagerFactory usando el nombre de la unidad Y el mapa de propiedades
            return Persistence.createEntityManagerFactory("agregador-PU", props);

        } catch (Throwable ex) {
            System.err.println("La inicialización del EntityManagerFactory falló. " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }
*/
    public static EntityManagerFactory getEntityManagerFactory() {
        return entityManagerFactory;
    }

    public static EntityManager getEntityManager() {
        return entityManagerFactory.createEntityManager();
    }

}