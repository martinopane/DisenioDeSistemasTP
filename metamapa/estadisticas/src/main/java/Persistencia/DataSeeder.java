package Persistencia;

import Persistencia.Repositorios.*;

import jakarta.persistence.EntityManager;

public class DataSeeder {

    public static void seedIfEmpty() {
        /*EntityManager em = BDUtils.getEntityManager();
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

            String[] nombres = {"Buenos Aires","Cordoba","La Rioja","Sante Fe","Mendoza","Santiago Del Estero","Jujuy","Catamarca","Salta","Formosa","Misiones","Entre Rios","La Pampa","Corrientes","Chaco","San Luis","Neuquen","Chubut","Santa Cruz","Tierra del Fuego","CABA"};

            for (String nombre : nombres) {
                ProvinciaEntidad provincia = new ProvinciaEntidad(nombre);
                RepositorioProvincias.get().insert(provincia);
            }

            System.out.println("Seeder ejecutado con éxito.");

        } finally {
            em.close();
        }*/
    }
}
