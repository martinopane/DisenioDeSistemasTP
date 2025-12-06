package presentacion.Api.publica;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import modelo.Colecciones.Contribuyente;
import modelo.Colecciones.Cuenta;
import modelo.Colecciones.Permiso;
import modelo.Colecciones.Rol;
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
            ctx.status(HttpStatus.UNAUTHORIZED).json(Map.of("error", "Token inválido o falta autenticación"));
            return;
        }

        EntityManager em = JPAUtil.getEntityManager();

        try {
            Cuenta cuenta = null;

            // 2. Buscar cuenta por Keycloak ID
            try {
                cuenta = em.createQuery("SELECT c FROM Cuenta c WHERE c.keycloakId = :kid", Cuenta.class)
                        .setParameter("kid", keycloakId)
                        .getSingleResult();
            } catch (NoResultException e) {
                // No se encontró por ID de Keycloak.
                // 3. ESTRATEGIA DE VINCULACIÓN O CREACIÓN

                em.getTransaction().begin();
                try {
                    // A. Intentamos buscar por USERNAME (para vincular admins precargados)
                    try {
                        cuenta = em.createQuery("SELECT c FROM Cuenta c WHERE c.user = :user", Cuenta.class)
                                .setParameter("user", username)
                                .getSingleResult();

                        // Si existe, actualizamos su Keycloak ID y Email
                        cuenta.setKeycloakId(keycloakId);
                        cuenta.setEmail(email);
                        em.merge(cuenta);
                        System.out.println("Cuenta existente vinculada: " + username);

                    } catch (NoResultException exUser) {
                        // B. Si no existe por username, CREAMOS UNO NUEVO COMPLETO
                        String nombreFinal = (nombreReal != null && !nombreReal.isEmpty()) ? nombreReal : username;
                        String apellidoFinal = (apellidoReal != null && !apellidoReal.isEmpty()) ? apellidoReal : "Sin Apellido";

                        Contribuyente nuevoContribuyente = new Contribuyente(nombreFinal, apellidoFinal, LocalDate.now());

                        // No necesitamos persistir el contribuyente por separado si usamos CascadeType.ALL en Cuenta,
                        // pero para asegurar que tenga ID, lo hacemos así o confiamos en el cascade.
                        // Lo haremos explícito para evitar problemas de ID nulo.
                        em.persist(nuevoContribuyente);

                        cuenta = new Cuenta();
                        cuenta.setUser(username);
                        cuenta.setKeycloakId(keycloakId);
                        cuenta.setEmail(email);
                        cuenta.setEsAdministrador(false); // Por defecto
                        cuenta.setContribuyente(nuevoContribuyente);

                        em.persist(cuenta);
                        System.out.println("Nueva cuenta creada: " + username);
                    }

                    em.getTransaction().commit();
                } catch (Exception ex) {
                    if (em.getTransaction().isActive()) em.getTransaction().rollback();
                    throw ex;
                }
            }

            // 4. Construir respuesta (DTO)
            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("id", cuenta.getId());
            respuesta.put("username", cuenta.getUser());

            if (cuenta.getContribuyente() != null) {
                respuesta.put("nombre", cuenta.getContribuyente().getNombre());
                respuesta.put("apellido", cuenta.getContribuyente().getApellido());
                respuesta.put("contribuyente_id", cuenta.getContribuyente().getId());
            }

            // Roles
            List<String> roles = new ArrayList<>();
            if (Boolean.TRUE.equals(cuenta.getEsAdministrador())) {
                roles.add("ADMIN");
            }
            if (cuenta.getRoles() != null) {
                for (Rol r : cuenta.getRoles()) {
                    roles.add(r.getNombre());
                }
            }
            respuesta.put("roles", roles);

            // Permisos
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
            if (Boolean.TRUE.equals(cuenta.getEsAdministrador())) {
                permisos.add("admin.todo");
            }
            respuesta.put("permissions", permisos);

            ctx.json(respuesta);

        } catch (Exception e) {
            e.printStackTrace();
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).json(Map.of("error", e.getMessage()));
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}