package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import Middlewares.AuthMiddleware;
import io.javalin.Javalin;
import io.javalin.http.BadRequestResponse;
import io.javalin.http.HandlerType;
import io.javalin.validation.JavalinValidation;
import io.javalin.plugin.bundled.RouteOverviewPlugin;
import modelo.Agregador.TareasDeCarga;

import persistencia.*;
import presentacion.Api.administrativa.UsuarioAdminController;
import presentacion.Api.publica.AuthController;
import presentacion.Api.publica.ModoNavegacion;

public class Main {
    public static void main(String[] args) {


        if (args.length > 0 && args[0].equalsIgnoreCase("--leer_fuentes_disponibles")) {
            JPAUtil.getEntityManagerFactory();
            TareasDeCarga.ejecutarCargas();
            return;
        }
        Javalin api_publica = Javalin.create(
                        javalinConfig -> {
                            javalinConfig.plugins.enableCors(cors -> {
                                cors.add(it -> it.anyHost());
                            });
                            javalinConfig.plugins.register(new RouteOverviewPlugin("/"));
                            javalinConfig.staticFiles.add("/static");
                        }
                )

                .start(System.getenv("PUBLIC_API_PORT") != null ? Integer.parseInt(System.getenv("PUBLIC_API_PORT")) : 8080);

        api_publica.before(ctx -> {
            System.out.println("📢 PETICIÓN ENTRANTE: [" + ctx.method() + "] " + ctx.path());
        });

        Javalin api_administrativa = Javalin.create(javalinConfig -> {
                    javalinConfig.plugins.enableCors(cors -> {
                        cors.add(it -> it.anyHost());
                    });
                            javalinConfig.plugins.register(new RouteOverviewPlugin("/"));
                            javalinConfig.staticFiles.add("/static");
                        }
                )

                .start(System.getenv("ADMIN_API_PORT") != null ? Integer.parseInt(System.getenv("ADMIN_API_PORT")) : 8081);

        UsuarioAdminController usuarioAdminController = new UsuarioAdminController();
        AuthController authController = new AuthController();
        AuthMiddleware authMiddleware = new AuthMiddleware();

        presentacion.Api.publica.ColeccionController.addRoutes(api_publica);
        presentacion.Api.administrativa.ColeccionController.addRoutes(api_administrativa);
        presentacion.Api.administrativa.HechoController.addRoutes(api_administrativa);
        presentacion.Api.publica.HechoController.addRoutes(api_publica);
        presentacion.Api.publica.AuthController authControllerPublic = new presentacion.Api.publica.AuthController();
        authControllerPublic.addRoutes(api_publica);
        authControllerPublic.addRoutes(api_administrativa);
        usuarioAdminController.addRoutes(api_administrativa);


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

            // Rutas públicas: GETs que NO sean mis-hechos, o POST de creación de hecho
            boolean esRutaPublica =
                    (method.equals("GET") && !esMisHechos) ||
                            (method.equals("POST") && path.equals("/api/hechos"));

            try {
                if (esRutaPublica) {
                    // Intenta validar pero no falla si no hay token
                    Middlewares.AuthMiddleware.validarTokenOpcional(ctx);
                } else {
                    // Requiere token obligatorio (Mis Hechos cae aquí)
                    // System.out.println("🔒 Validando token obligatorio para: " + path);
                    Middlewares.AuthMiddleware.validarToken(ctx);
                }
            } catch (Exception e) {
                System.out.println("❌ Bloqueo en Main para " + path + ": " + e.getMessage());
                throw e; // Relanzar para que Javalin devuelva el error al cliente
            }
        });

        api_administrativa.before("/admin/*", ctx -> {
            if (ctx.method().name().equals("OPTIONS")) return;
            new AuthMiddleware().verificarAdmin(ctx);
        });
        presentacion.Api.publica.UsuarioController.addRoutes(api_publica);

        JPAUtil.getEntityManagerFactory();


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
    }

       /*
        //===================TIMER QUE EJECUTA LA CARGA DE DINAMICO Y ESTATICO===================
        // Programar la tarea del Agregador para que se ejecute periódicamente
        System.out.println("Programando Tarea de Agregación...");
        Timer timer = new Timer(true);
        Agregador tareaAgregador = Agregador.getInstancia();

        long delayInicial = 10000;
        long periodo = 300;

        timer.scheduleAtFixedRate(tareaAgregador, delayInicial, periodo);

        System.out.println("Tarea de Agregación programada. Primera ejecución en 10 segundos, luego cada 3 HORAS.");

        */


}