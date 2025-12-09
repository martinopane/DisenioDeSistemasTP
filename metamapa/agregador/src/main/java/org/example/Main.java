package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import io.javalin.Javalin;
import io.javalin.http.BadRequestResponse;
import io.javalin.http.HandlerType;
import io.javalin.validation.JavalinValidation;
import io.javalin.plugin.bundled.RouteOverviewPlugin;
import modelo.Agregador.TareasDeCarga;

import persistencia.*;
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

        presentacion.Api.publica.ColeccionController.addRoutes(api_publica);
        presentacion.Api.administrativa.ColeccionController.addRoutes(api_administrativa);
        presentacion.Api.administrativa.HechoController.addRoutes(api_administrativa);
        presentacion.Api.publica.HechoController.addRoutes(api_publica);

        api_publica.before("/api/*", ctx -> {
            if (ctx.path().startsWith("/api/multimedia/")) {
                return;
            }
            middlewares.AuthMiddleware.validarToken(ctx);
        });

        // 2. Ruta /hechos
        api_publica.before("/hechos", ctx -> {
            if (ctx.method().equals(HandlerType.POST)) {
                middlewares.AuthMiddleware.validarTokenOpcional(ctx);
            }
        });

        // 3. Ruta /solicitudes ESTRICTA (Solo usuarios logueados pueden denunciar/pedir bajas)
        api_publica.before("/solicitudes", ctx -> {
            if (ctx.method().equals(HandlerType.POST)) {
                middlewares.AuthMiddleware.validarToken(ctx);
            }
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

    }


    //Incializa la bd sin el init de sql asi da el orden a tiempo del agregador cree hibernate y levante bd sql
    // DataSeeder.seedIfEmpty();

    //COMADNO EJECUTAR PRUEBA A MANO DE NORMALIZACION
    // util.PruebaNormalizacion.probarNormalizacionManual();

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



        /*TEST API TARDUCCION
        // ----- INICIO: CÓDIGO DE PRUEBA TEMPORAL -----
        System.out.println("--- INICIO TEST DE UBICACION (NOMINATIM) ---");
        try {
            // Coordenadas del Obelisco de Buenos Aires
            Double latitudPrueba = -34.6037;
            Double longitudPrueba = -58.3816;

            System.out.println("Buscando coordenadas: " + latitudPrueba + ", " + longitudPrueba);

            // 1. Obtenemos la instancia del servicio
            ExternalUbicacion servicio = ExternalUbicacion.getInstancia();

            // 2. Llamamos al método nuevo
            Ubicacion ubicacion = servicio.obtenerUbicacionNormalizada(latitudPrueba, longitudPrueba);

            // 3. Imprimimos los resultados
            System.out.println("Resultado de la API:");
            System.out.println("País: " + ubicacion.getPais());
            System.out.println("Provincia: " + ubicacion.getProvincia());
            System.out.println("Ciudad: " + ubicacion.getCiudad());

        } catch (Exception e) {
            System.err.println("Error durante el test de Nominatim:");
            e.printStackTrace();
        }
        System.out.println("--- FIN TEST DE UBICACION ---");
        // ----- FIN: CÓDIGO DE PRUEBA TEMPORAL -----
        */
}