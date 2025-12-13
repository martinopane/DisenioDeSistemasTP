package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import Middlewares.AuthMiddleware;
import io.javalin.Javalin;
import io.javalin.http.BadRequestResponse;
import io.javalin.validation.JavalinValidation;
import io.javalin.plugin.bundled.RouteOverviewPlugin;
import modelo.Agregador.TareasDeCarga;

import persistencia.*;
import presentacion.Api.administrativa.UsuarioAdminController;
import presentacion.Api.publica.ModoNavegacion;

public class Main {
    public static void main(String[] args) {


        System.out.println("🔄 [INIT] Inicializando EntityManagerFactory...");
        // Inicializamos JPA antes de levantar la API para asegurar conexión a DB
        JPAUtil.getEntityManagerFactory();

        if (args.length > 0 && args[0].equalsIgnoreCase("--leer_fuentes_disponibles")) {
            TareasDeCarga.ejecutarCargas();
            return;
        }

        // 1. Configuración de API PÚBLICA (Puerto 8080)
        Javalin api_publica = Javalin.create(config -> {
            config.plugins.enableCors(cors -> {
                cors.add(it -> it.anyHost());
            });
            config.plugins.register(new RouteOverviewPlugin("/"));
            config.staticFiles.add("/static");
        });

        // 2. Configuración de API ADMINISTRATIVA (Puerto 8081)
        Javalin api_administrativa = Javalin.create(config -> {
            config.plugins.enableCors(cors -> {
                cors.add(it -> it.anyHost());
            });
            config.plugins.register(new RouteOverviewPlugin("/"));
            config.staticFiles.add("/static");
        });

        // ==========================================
        //       MIDDLEWARES Y RUTAS (Registro)
        // ==========================================

        // Logs de entrada
        api_publica.before(ctx -> System.out.println("📢 [PUBLIC] " + ctx.method() + " " + ctx.path()));
        api_administrativa.before(ctx -> System.out.println("🛡️ [ADMIN] " + ctx.method() + " " + ctx.path()));

        // Rutas de API Pública
        presentacion.Api.publica.ColeccionController.addRoutes(api_publica);
        presentacion.Api.publica.HechoController.addRoutes(api_publica);
        presentacion.Api.publica.UsuarioController.addRoutes(api_publica);
        presentacion.Api.publica.FuenteController.addRoutes(api_publica);

        presentacion.Api.publica.AuthController authControllerPublic = new presentacion.Api.publica.AuthController();
        authControllerPublic.addRoutes(api_publica);

        // Rutas de API Administrativa
        presentacion.Api.administrativa.ColeccionController.addRoutes(api_administrativa);
        presentacion.Api.administrativa.HechoController.addRoutes(api_administrativa);

        // También agregamos auth a la administrativa si es necesario para login interno
        authControllerPublic.addRoutes(api_administrativa);

        // AQUI ESTABA EL PROBLEMA: Registrar esto antes de iniciar el servidor
        UsuarioAdminController.addRoutes(api_administrativa);

        // Middleware de Seguridad (API Pública)
        api_publica.before("/api/*", ctx -> {
            ctx.header("Access-Control-Allow-Origin", "*");
            ctx.header("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
            ctx.header("Access-Control-Allow-Headers", "Authorization, Content-Type");

            if (ctx.method().name().equals("OPTIONS")) {
                ctx.status(200);
                return;
            }

            String path = ctx.path();
            String method = ctx.method().name();

            if (path.startsWith("/api/auth/") || path.startsWith("/api/multimedia/")) {
                return;
            }

            boolean esMisHechos = path.contains("/mis-hechos");
            boolean esRutaPublica = (method.equals("GET") && !esMisHechos) ||
                    (method.equals("POST") && path.equals("/api/hechos"));

            try {
                if (esRutaPublica) {
                    Middlewares.AuthMiddleware.validarTokenOpcional(ctx);
                } else {
                    Middlewares.AuthMiddleware.validarToken(ctx);
                }
            } catch (Exception e) {
                System.out.println("❌ Bloqueo en Main para " + path + ": " + e.getMessage());
                throw e;
            }
        });

        // Middleware de Seguridad (API Administrativa)
        api_administrativa.before("/admin/*", ctx -> {
            if (ctx.method().name().equals("OPTIONS")) return;
            new AuthMiddleware().verificarAdmin(ctx);
        });

        // Validaciones globales de tipos
        JavalinValidation.register(LocalDate.class, s -> {
            try {
                return LocalDate.parse(s);
            } catch (DateTimeParseException e) {
                throw new BadRequestResponse("Formato de fecha inválido. Usar YYYY-MM-DD.");
            }
        });
        JavalinValidation.register(ModoNavegacion.class, s -> {
            try {
                return ModoNavegacion.valueOf(s.toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new BadRequestResponse("Modo de navegación inválido. Usar 'CURADA' o 'IRRESTRICTA'.");
            }
        });

        // Sembrar datos iniciales si es necesario
        new DataSeeder().sembrarDatos();

        // ==========================================
        //           INICIO DE SERVIDORES
        // ==========================================

        int portPublic = System.getenv("PUBLIC_API_PORT") != null ? Integer.parseInt(System.getenv("PUBLIC_API_PORT")) : 8080;
        int portAdmin = System.getenv("ADMIN_API_PORT") != null ? Integer.parseInt(System.getenv("ADMIN_API_PORT")) : 8081;

        System.out.println("🚀 Iniciando API Pública en puerto " + portPublic);
        api_publica.start(portPublic);

        System.out.println("🚀 Iniciando API Administrativa en puerto " + portAdmin);
        api_administrativa.start(portAdmin);
    }
}