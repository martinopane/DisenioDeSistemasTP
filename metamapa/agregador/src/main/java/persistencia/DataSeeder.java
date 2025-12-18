package persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import modelo.Colecciones.Contribuyente;
import modelo.Colecciones.Cuenta;
import modelo.Colecciones.Rol;
import util.SeguridadUtils;

import java.time.LocalDate;

public class DataSeeder {

    public void sembrarDatos() {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            Rol rolAdmin = crearOObtenerRol(em, "ADMIN");
            Rol rolUsuario = crearOObtenerRol(em, "USUARIO");

            Cuenta adminCuenta = buscarCuentaPorNombre(em, "admin");

            if (adminCuenta == null) {
                System.out.println("Sembrando usuario Admin por defecto...");

                Contribuyente contribuyenteAdmin = new Contribuyente();
                contribuyenteAdmin.setNombre("Administrador");
                contribuyenteAdmin.setApellido("Sistema");
                contribuyenteAdmin.setFechaNacimiento(LocalDate.of(2000, 1, 1)); // Fecha dummy

                em.persist(contribuyenteAdmin);


                Cuenta nuevoAdmin = new Cuenta();
                nuevoAdmin.setUser("admin");
                nuevoAdmin.setEmail("admin@metamapa.com");
                nuevoAdmin.setEsAdministrador(true);


                nuevoAdmin.setContribuyente(contribuyenteAdmin);

                nuevoAdmin.setPasswordHash(SeguridadUtils.hashPassword("admin123"));

                nuevoAdmin.agregarRol(rolAdmin);

                em.persist(nuevoAdmin);
                System.out.println("Usuario Admin sembrado exitosamente.");
            }

            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace(); 
        } finally {
            em.close();
        }
    }

    private Rol crearOObtenerRol(EntityManager em, String nombre) {
        try {
            return em.createQuery("SELECT r FROM Rol r WHERE r.nombre = :nombre", Rol.class)
                    .setParameter("nombre", nombre)
                    .getSingleResult();
        } catch (NoResultException e) {
            Rol nuevoRol = new Rol(nombre);
            em.persist(nuevoRol);
            return nuevoRol;
        }
    }

    private Cuenta buscarCuentaPorNombre(EntityManager em, String nombre) {
        try {
            // OJO: El campo en la clase Java se llama 'user', no 'nombreUsuario'
            return em.createQuery("SELECT c FROM Cuenta c WHERE c.user = :nombre", Cuenta.class)
                    .setParameter("nombre", nombre)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}