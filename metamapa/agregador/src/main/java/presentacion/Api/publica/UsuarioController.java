package presentacion.Api.publica;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import modelo.Colecciones.Contribuyente;
import modelo.Colecciones.Cuenta;
import modelo.Colecciones.Rol;
import modelo.Colecciones.Permiso;
import persistencia.JPAUtil;
import java.time.LocalDate;
import java.util.*;

public class UsuarioController {

    public static void addRoutes(Javalin app) {
        app.get("/api/me", UsuarioController::obtenerPerfil);
    }

    private static void obtenerPerfil(Context ctx) {
        // 1. Obtener datos del Token (inyectados por AuthMiddleware)
        String keycloakId = ctx.attribute("keycloak_id");
        String username = ctx.attribute("username");
        String email = ctx.attribute("email");
        String nombreReal = ctx.attribute("given_name");
        String apellidoReal = ctx.attribute("family_name");

        if (keycloakId == null) {
            ctx.status(HttpStatus.UNAUTHORIZED).json("Token inválido o falta autenticación");
            return;
        }

        EntityManager em = JPAUtil.getEntityManager();

        try {
            Cuenta cuenta = null;

            // 2. Intentar buscar la cuenta existente por Keycloak ID
            try {
                cuenta = em.createQuery("SELECT c FROM Cuenta c WHERE c.keycloakId = :kid", Cuenta.class)
                        .setParameter("kid", keycloakId)
                        .getSingleResult();
            } catch (NoResultException e) {
                // No existe la cuenta vinculada, vamos a crearla o vincularla.

                // === ESTRATEGIA DE CREACIÓN EN 2 PASOS (SOLUCIÓN AL ERROR DE NULL ID) ===

                Long nuevoContribuyenteId = null;

                // PASO A: Guardar Contribuyente en su propia transacción
                em.getTransaction().begin();
                try {
                    String nombreFinal = (nombreReal != null && !nombreReal.isEmpty()) ? nombreReal : username;
                    String apellidoFinal = (apellidoReal != null && !apellidoReal.isEmpty()) ? apellidoReal : "Sin Apellido";

                    Contribuyente nuevoContribuyente = new Contribuyente(nombreFinal, apellidoFinal, LocalDate.now());

                    em.persist(nuevoContribuyente);
                    em.flush(); // Forzamos el INSERT para obtener el ID
                    nuevoContribuyenteId = nuevoContribuyente.getId();

                    em.getTransaction().commit();
                } catch (Exception ex) {
                    if (em.getTransaction().isActive()) em.getTransaction().rollback();
                    throw ex; // Re-lanzar para salir
                }

                // PASO B: Guardar Cuenta en una NUEVA transacción
                // Al iniciar una nueva transacción y buscar por ID, nos aseguramos de tener
                // una referencia válida y gestionada que Hibernate entiende.
                em.getTransaction().begin();
                try {
                    // Recuperamos el contribuyente "fresco" de la BD
                    Contribuyente contribuyenteManaged = em.find(Contribuyente.class, nuevoContribuyenteId);

                    cuenta = new Cuenta();
                    cuenta.setUser(username);
                    cuenta.setKeycloakId(keycloakId);
                    cuenta.setEmail(email);
                    cuenta.setEsAdministrador(false); // Por defecto no es admin

                    // Asignamos la relación. Como 'contribuyenteManaged' ya existe en BD, no hay error.
                    cuenta.setContribuyente(contribuyenteManaged);

                    em.persist(cuenta);
                    em.getTransaction().commit();

                    System.out.println("Cuenta creada exitosamente para usuario: " + username);

                } catch (Exception ex) {
                    if (em.getTransaction().isActive()) em.getTransaction().rollback();
                    // Si falla crear la cuenta, deberíamos intentar borrar el contribuyente huérfano (opcional)
                    throw ex;
                }
            }

            // 3. Construir la respuesta JSON (DTO)
            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("id", cuenta.getId());
            respuesta.put("username", cuenta.getUser());

            if (cuenta.getContribuyente() != null) {
                respuesta.put("nombre", cuenta.getContribuyente().getNombre());
                respuesta.put("apellido", cuenta.getContribuyente().getApellido());
                respuesta.put("contribuyente_id", cuenta.getContribuyente().getId());
            }

            // Mapear Roles
            List<String> roles = new ArrayList<>();
            // Compatibilidad con flag legacy
            if (Boolean.TRUE.equals(cuenta.getEsAdministrador())) {
                roles.add("ADMIN");
            }
            // Roles nuevos de la tabla intermedia
            if (cuenta.getRoles() != null) {
                for (Rol r : cuenta.getRoles()) {
                    roles.add(r.getNombre());
                }
            }
            respuesta.put("roles", roles);

            // Mapear Permisos (Aplanados)
            Set<String> permisos = new HashSet<>();
            if (cuenta.getRoles() != null) {
                for (Rol r : cuenta.getRoles()) {
                    if (r.getPermisos() != null) {
                        for (Permiso p : r.getPermisos()) {
                            permisos.add(p.getNombre());
                        }
                    }
                }
            }
            // Permiso comodín para admins legacy
            if (Boolean.TRUE.equals(cuenta.getEsAdministrador())) {
                permisos.add("admin.todo");
            }
            respuesta.put("permissions", permisos);

            // Enviar respuesta
            ctx.json(respuesta);

        } catch (Exception e) {
            e.printStackTrace(); // Importante para ver errores en logs de Docker
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).json("Error interno del servidor: " + e.getMessage());
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}