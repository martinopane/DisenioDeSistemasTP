package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import Middlewares.AuthMiddleware;
import io.javalin.Javalin;
import io.javalin.http.BadRequestResponse;
import io.javalin.validation.JavalinValidation;
import io.javalin.plugin.bundled.RouteOverviewPlugin;
import modelo.Agregador.Agregador;
import presentacion.Api.publica.GraphQLController;
import java.io.IOException;
import java.util.Set;
import java.util.Timer;

import modelo.Agregador.TareasDeCarga;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.util.thread.QueuedThreadPool;

import persistencia.*;
import presentacion.Api.administrativa.UsuarioAdminController;
import presentacion.Api.publica.ModoNavegacion;

public class Main {
    public static void main(String[] args) {


        System.out.println("🔄 [INIT] Inicializando EntityManagerFactory...");

        JPAUtil.getEntityManagerFactory();

        if (args.length > 0 && args[0].equalsIgnoreCase("--leer_fuentes_disponibles")) {
            TareasDeCarga.ejecutarCargas();
            return;
        }

        String enableAgregador = System.getenv("AGREGADOR_TIMER_ENABLE");
        if (enableAgregador != null && Set.of("true", "1", "yes").contains(enableAgregador.toLowerCase())) {

            String delayEnv = System.getenv("AGREGADOR_TIMER_DELAY");
            String periodEnv = System.getenv("AGREGADOR_TIMER_PERIOD");

            System.out.println("⏲️ [TIMER] Iniciando tareas periódicas del Agregador. Delay: " + delayEnv + " ms, Periodo: " + periodEnv + " ms");

            Timer timer = new Timer();
            Agregador agregador = Agregador.getInstancia();
            long delay = Long.parseLong(delayEnv);
            long period = Long.parseLong(periodEnv);
            timer.scheduleAtFixedRate(agregador, delay, period);
        }

        Javalin api_publica = Javalin.create(config -> {
            config.jetty.server(() -> {
                QueuedThreadPool pool = new QueuedThreadPool();
                pool.setName("jetty-server-public");
                return new Server(pool);
            });

            config.plugins.enableCors(cors -> {
                cors.add(it -> it.anyHost());
            });
            config.plugins.register(new RouteOverviewPlugin("/"));
            config.staticFiles.add("/static");
        });

        Javalin api_administrativa = Javalin.create(config -> {

            config.jetty.server(() -> {
                QueuedThreadPool pool = new QueuedThreadPool();
                pool.setName("jetty-server-admin");
                return new Server(pool);
            });

            config.plugins.enableCors(cors -> {
                cors.add(it -> it.anyHost());
            });
            config.plugins.register(new RouteOverviewPlugin("/"));
            config.staticFiles.add("/static");
        });

        api_publica.before(ctx -> System.out.println("📢 [PUBLIC] " + ctx.method() + " " + ctx.path()));
        api_administrativa.before(ctx -> System.out.println("🛡️ [ADMIN] " + ctx.method() + " " + ctx.path()));

        // Rutas de API Pública
        presentacion.Api.publica.ColeccionController.addRoutes(api_publica);
        presentacion.Api.publica.HechoController.addRoutes(api_publica);
        presentacion.Api.publica.UsuarioController.addRoutes(api_publica);
        presentacion.Api.publica.FuenteController.addRoutes(api_publica);

        presentacion.Api.publica.CategoriaController.addRoutes(api_publica);

        presentacion.Api.publica.AuthController authControllerPublic = new presentacion.Api.publica.AuthController();
        authControllerPublic.addRoutes(api_publica);

        // Rutas de API Administrativa
        presentacion.Api.administrativa.ColeccionController.addRoutes(api_administrativa);
        presentacion.Api.administrativa.HechoController.addRoutes(api_administrativa);

        authControllerPublic.addRoutes(api_administrativa);

        UsuarioAdminController.addRoutes(api_administrativa);


        try {
            GraphQLController graphQLController = new GraphQLController();

            // Ruta definida como /api/graphql
            api_publica.post("/api/graphql", graphQLController::handle);

            String portLog = System.getenv("PUBLIC_API_PORT");
            System.out.println("⚛️ GraphQL listo en :" + portLog + "/api/graphql");

        } catch (IOException e) {
            System.err.println("❌ Error iniciando GraphQL: " + e.getMessage());
        }


        api_publica.before("/api/*", ctx -> {

            if (ctx.method().name().equals("OPTIONS")) {
                return;
            }

            String path = ctx.path();
            String method = ctx.method().name();

            if (path.startsWith("/api/auth/") || path.startsWith("/api/multimedia/")) {
                return;
            }

            if (path.contains("/graphql")) {
                System.out.println("🔍 [DEBUG] GraphQL Request. Auth opcional.");
                Middlewares.AuthMiddleware.validarTokenOpcional(ctx);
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

        // Middleware de Seguridad Administrativa
        api_administrativa.before("/admin/*", ctx -> {
            if (ctx.method().name().equals("OPTIONS")) return;
            new AuthMiddleware().verificarAdmin(ctx);
        });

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

        new DataSeeder().sembrarDatos();

        int portPublic = Integer.parseInt(System.getenv("PUBLIC_API_PORT"));
        int portAdmin = Integer.parseInt(System.getenv("ADMIN_API_PORT"));

        System.out.println("🚀 Iniciando API Pública en puerto " + portPublic);
        api_publica.start(portPublic);

        System.out.println("🚀 Iniciando API Administrativa en puerto " + portAdmin);
        api_administrativa.start(portAdmin);
    }
}