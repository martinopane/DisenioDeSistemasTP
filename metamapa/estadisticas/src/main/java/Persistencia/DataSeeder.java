package Persistencia;

import Persistencia.Repositorios.*;

import jakarta.persistence.EntityManager;

public class DataSeeder {

    public static void seedIfEmpty() {
        EntityManager em = BDUtils.getEntityManager();
        try {
            // Verificamos si la tabla de cuentas ya tiene datos.
            boolean isSeeded = !em.createQuery("FROM Coleccion ", Coleccion.class)
                    .setMaxResults(1)
                    .getResultList()
                    .isEmpty();

            if (isSeeded) {
                System.out.println("La base de datos ya contiene datos. No se ejecutará el seeder.");
                return;
            }

            System.out.println("Base de datos vacía. Ejecutando seeder...");

            Categoria categoria = new Categoria("prueba");
            RepositorioCategorias.get().insert(categoria);

            Coleccion coleccion = new Coleccion("idi123ij123o");
            RepositorioColecciones.get().insert(coleccion);

            Provincia buenos_aires = new Provincia("Buenos Aires");
            Provincia cordoba = new Provincia("Cordoba");

            RepositorioProvincias.get().insert(buenos_aires);
            RepositorioProvincias.get().insert(cordoba);

            System.out.println("Seeder ejecutado con éxito.");

        } finally {
            em.close();
        }
    }
}
