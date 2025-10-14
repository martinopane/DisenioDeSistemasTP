package persistencia;

import jakarta.persistence.EntityManager;
import modelo.Colecciones.Contribuyente;
import modelo.Colecciones.Cuenta;


public class DataSeeder {

    public static void seedIfEmpty() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            // Verificamos si la tabla de cuentas ya tiene datos.
            boolean isSeeded = !em.createQuery("FROM Cuenta", Cuenta.class)
                    .setMaxResults(1)
                    .getResultList()
                    .isEmpty();

            if (isSeeded) {
                System.out.println("La base de datos ya contiene datos. No se ejecutará el seeder.");
                return;
            }

            System.out.println("Base de datos vacía. Ejecutando seeder...");

            em.getTransaction().begin();

            // Crear Contribuyentes
            Contribuyente adminContribuyente = new Contribuyente();
            adminContribuyente.setNombre("Admin");
            adminContribuyente.setApellido("User");
            adminContribuyente.setFechaNacimiento(java.time.LocalDate.of(1990, 1, 1));
            em.persist(adminContribuyente);

            Contribuyente juanContribuyente = new Contribuyente();
            juanContribuyente.setNombre("Juan");
            juanContribuyente.setApellido("Perez");
            juanContribuyente.setFechaNacimiento(java.time.LocalDate.of(1995, 5, 10));
            em.persist(juanContribuyente);

            // Crear Cuentas
            Cuenta adminCuenta = new Cuenta();
            adminCuenta.setUser("usuario_admin");
            adminCuenta.setContribuyente(adminContribuyente);
            adminCuenta.setDefaultAnonimo(false);
            adminCuenta.setEsAdministrador(true);
            em.persist(adminCuenta);

            Cuenta juanCuenta = new Cuenta();
            juanCuenta.setUser("juan_perez");
            juanCuenta.setContribuyente(juanContribuyente);
            juanCuenta.setDefaultAnonimo(false);
            juanCuenta.setEsAdministrador(false);
            em.persist(juanCuenta);

            // los INSERT para Categorias, Ubicaciones, Fuentes, etc.
            // Por ahora, lo dejamos con los usuarios que es lo crítico para las pruebas.

            em.getTransaction().commit();
            System.out.println("Seeder ejecutado con éxito.");

        } finally {
            em.close();
        }
    }
}