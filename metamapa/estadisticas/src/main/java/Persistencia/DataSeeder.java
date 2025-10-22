package Persistencia;

import Persistencia.Repositorios.*;

import jakarta.persistence.EntityManager;

public class DataSeeder {

    public static void seedIfEmpty() {
        EntityManager em = BDUtils.getEntityManager();
        try {
            // Verificamos si la tabla de cuentas ya tiene datos.
            boolean isSeeded = !em.createQuery("FROM ColeccionEntidad ", ColeccionEntidad.class)
                    .setMaxResults(1)
                    .getResultList()
                    .isEmpty();

            if (isSeeded) {
                System.out.println("La base de datos ya contiene datos. No se ejecutará el seeder.");
                return;
            }

            System.out.println("Base de datos vacía. Ejecutando seeder...");

            CategoriaEntidad categoriaEntidad = new CategoriaEntidad("prueba");
            RepositorioCategorias.get().insert(categoriaEntidad);

            ColeccionEntidad coleccionEntidad = new ColeccionEntidad("idi123ij123o");
            RepositorioColecciones.get().insert(coleccionEntidad);

            ProvinciaEntidad buenos_aires = new ProvinciaEntidad("Buenos Aires");
            ProvinciaEntidad cordoba = new ProvinciaEntidad("Cordoba");

            RepositorioProvincias.get().insert(buenos_aires);
            RepositorioProvincias.get().insert(cordoba);

            System.out.println("Seeder ejecutado con éxito.");

        } finally {
            em.close();
        }
    }
}
