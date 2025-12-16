package presentacion.Api.publica;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import io.javalin.http.UnauthorizedResponse;
import jakarta.persistence.EntityManager;
import modelo.Colecciones.*;
import modelo.SolicitudEliminacion.SolicitudEliminacion;
import persistencia.JPAUtil;
import persistencia.RepositorioCuentas;
import persistencia.RepositorioHechos;
import persistencia.RepositorioSolicitudes;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public class UsuarioController {

    public static void addRoutes(Javalin app) {
        app.get("/api/me", UsuarioController::obtenerPerfil);
        app.get("/api/mis-hechos", UsuarioController::misHechos);
        app.get("/api/mis-solicitudes", UsuarioController::misSolicitudes);
        app.post("/api/me/completar-perfil", UsuarioController::completarPerfil);
    }

    private static void misHechos(Context ctx) {
        Cuenta cuenta = obtenerCuentaDelContexto(ctx);

        if (cuenta == null) {
            ctx.status(HttpStatus.UNAUTHORIZED).result("Debe iniciar sesión");
            return;
        }

        if (cuenta.getContribuyente() == null) {
            ctx.json(List.of());
            return;
        }

        List<Hecho> hechos = RepositorioHechos.getInstancia().buscarPorContribuyente(cuenta.getContribuyente().getId());

        List<Map<String, Object>> result = hechos.stream().map(h -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", h.getId());
            map.put("titulo", h.getTitulo());
            map.put("fechaHecho", h.getFechaHecho().toString());
            map.put("estado", h.getEstado() != null ? h.getEstado().toString() : null);
            map.put("comentarioRevision", h.getComentarioRevision());

            return map;
        }).collect(Collectors.toList());

        ctx.json(result);
    }
    private static Cuenta obtenerCuentaDelContexto(Context ctx) {

        Cuenta cuenta = ctx.attribute("usuario");
        if (cuenta == null) {

            String idStr = ctx.attribute("idUsuario");
            if (idStr != null) {
                return RepositorioCuentas.getInstancia().buscarPorId(Long.parseLong(idStr));
            }
        }
        return cuenta;
    }
    private static void obtenerPerfil(Context ctx) {
        Cuenta cuenta = obtenerCuentaDelContexto(ctx);
        if (cuenta == null) {
            throw new UnauthorizedResponse("Usuario no autenticado o token inválido");
        }

        EntityManager em = JPAUtil.getEntityManager();
        try {
            cuenta = em.find(Cuenta.class, cuenta.getId());
            if (cuenta == null) throw new UnauthorizedResponse("Usuario no encontrado DB");

            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("id", cuenta.getId());
            respuesta.put("username", cuenta.getUser());

            if (cuenta.getContribuyente() != null) {
                respuesta.put("nombre", cuenta.getContribuyente().getNombre());
                respuesta.put("apellido", cuenta.getContribuyente().getApellido());
                respuesta.put("contribuyente_id", cuenta.getContribuyente().getId());
            }

            // Roles y Permisos (Lógica existente)
            List<String> roles = new ArrayList<>();
            if (Boolean.TRUE.equals(cuenta.getEsAdministrador())) roles.add("ADMIN");
            if (cuenta.getRoles() != null) {
                cuenta.getRoles().forEach(r -> roles.add(r.getNombre()));
            }
            respuesta.put("roles", roles);

            Set<String> permisos = new HashSet<>();
            if (cuenta.getRoles() != null) {
                cuenta.getRoles().forEach(r -> {
                    if (r.getPermisos() != null) r.getPermisos().forEach(p -> permisos.add(p.getNombre()));
                });
            }
            if (Boolean.TRUE.equals(cuenta.getEsAdministrador())) permisos.add("admin.todo");
            respuesta.put("permissions", permisos);

            ctx.json(respuesta);
        } finally {
            em.close();
        }
    }

    private static void misSolicitudes(Context ctx) {
        Cuenta cuenta = obtenerCuentaDelContexto(ctx);

        if (cuenta == null) {
            ctx.status(HttpStatus.UNAUTHORIZED).result("Debe iniciar sesión");
            return;
        }

        List<SolicitudEliminacion> solicitudes = RepositorioSolicitudes.getSolicitudInstancia().obtenerPorSolicitante(cuenta.getId());

        List<Map<String, Object>> dtos = solicitudes.stream().map(s -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", s.getId());
            map.put("fechaSolicitud", s.getFechaSolicitud().toString());
            map.put("motivo", s.getDescripcion());

            // Nombre simple del estado
            map.put("estado", s.getEstado().getClass().getSimpleName().replace("Estado", "").toUpperCase());

            if (s.getHecho() != null) {
                map.put("hechoTitulo", s.getHecho().getTitulo());
                map.put("hechoId", s.getHecho().getId());
            } else {
                map.put("hechoTitulo", "Hecho Eliminado / Desconocido");
            }

            return map;
        }).collect(Collectors.toList());

        ctx.json(dtos);
    }

    private static void completarPerfil(Context ctx) {
        Cuenta cuenta = obtenerCuentaDelContexto(ctx);
        if (cuenta == null) {
            ctx.status(HttpStatus.UNAUTHORIZED).result("Debe iniciar sesión");
            return;
        }


        if (cuenta.getContribuyente() != null) {
            ctx.status(HttpStatus.BAD_REQUEST).result("El perfil ya está completo");
            return;
        }

        DatosPersonalesDTO body = ctx.bodyAsClass(DatosPersonalesDTO.class);

        if (body.nombre == null || body.apellido == null || body.fechaNacimiento == null) {
            ctx.status(HttpStatus.BAD_REQUEST).result("Faltan datos obligatorios (nombre, apellido, fechaNacimiento)");
            return;
        }

        try {
            LocalDate fecha = LocalDate.parse(body.fechaNacimiento);


            Contribuyente nuevoContribuyente = new Contribuyente(body.nombre, body.apellido, fecha);

            cuenta.setContribuyente(nuevoContribuyente);


            RepositorioCuentas.getInstancia().actualizar(cuenta);

            ctx.json(Map.of("mensaje", "Perfil completado exitosamente", "success", true));

        } catch (DateTimeParseException e) {
            ctx.status(HttpStatus.BAD_REQUEST).result("Formato de fecha inválido. Use YYYY-MM-DD");
        } catch (Exception e) {
            e.printStackTrace();
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).result("Error al guardar datos");
        }
    }

    private static class DatosPersonalesDTO {
        public String nombre;
        public String apellido;
        public String fechaNacimiento;
    }
}