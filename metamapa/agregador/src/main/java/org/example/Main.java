package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;


import io.javalin.Javalin;
import io.javalin.http.BadRequestResponse;
import io.javalin.validation.JavalinValidation;
import io.javalin.plugin.bundled.RouteOverviewPlugin;
import modelo.Agregador.TareasDeCarga;
import modelo.Colecciones.ExternalUbicacion;
import modelo.Colecciones.Ubicacion;
import persistencia.*;
import presentacion.Api.publica.ModoNavegacion;


public class Main {
    public static void main(String[] args) {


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
            System.out.println("Localidad: " + ubicacion.getLocalidad());

        } catch (Exception e) {
            System.err.println("Error durante el test de ubicacion: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println("--- FIN TEST DE UBICACION ---");

        // ----- FIN: CÓDIGO DE PRUEBA TEMPORAL -----
         */

        // --- LÓGICA DE ARGUMENTOS DE LÍNEA DE COMANDO ---
        if (args.length > 0 && args[0].equalsIgnoreCase("--leer_fuentes_disponibles")) {
            JPAUtil.getEntityManagerFactory();
            TareasDeCarga.ejecutarCargaEstatica();
            return;
        }

            /* LO COMENTO PORQ SI NO EJECUTA EL CARAGDOR ESTTAICO Y DA ERROR
        Timer timer = new Timer();
        Agregador agregador = Agregador.getInstancia();
        timer.scheduleAtFixedRate(agregador, 180000, 3600000);
        */

        Javalin api_publica = Javalin.create(javalinConfig -> {
                            javalinConfig.plugins.enableCors(cors -> {
                                cors.add(it -> it.anyHost());
                            }); // para poder hacer requests de un dominio a otro

                            javalinConfig.plugins.register(new RouteOverviewPlugin("/"));

                            javalinConfig.staticFiles.add("/static"); //recursos estaticos (HTML, CSS, JS, IMG)
                        }
                )

                .start(System.getenv("PUBLIC_API_PORT") != null ? Integer.parseInt(System.getenv("PUBLIC_API_PORT")) : 8080);

        Javalin api_administrativa = Javalin.create(javalinConfig -> {
                            javalinConfig.plugins.enableCors(cors -> {
                                cors.add(it -> it.anyHost());
                            }); // para poder hacer requests de un dominio a otro

                            javalinConfig.plugins.register(new RouteOverviewPlugin("/"));

                            javalinConfig.staticFiles.add("/static"); //recursos estaticos (HTML, CSS, JS, IMG)
                        }
                )
                //.get("/", ctx -> ctx.result("Hello World"))
                .start(System.getenv("ADMIN_API_PORT") != null ? Integer.parseInt(System.getenv("ADMIN_API_PORT")) : 8081);

        presentacion.Api.publica.ColeccionController.addRoutes(api_publica);
        presentacion.Api.administrativa.ColeccionController.addRoutes(api_administrativa);
        presentacion.Api.publica.HechoController.addRoutes(api_publica);


        JPAUtil.getEntityManagerFactory();
        //Incializa la bd sin el init de sql asi da el orden a tiempo del agregador cree hibernate y levante bd sql
       // DataSeeder.seedIfEmpty();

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
                // Si el valor no es "CURADA" ni "IRRESTRICTA" (ignorando mayúsculas/minúsculas)
                throw new BadRequestResponse("Modo de navegación inválido. Usar 'CURADA' o 'IRRESTRICTA'.");
            }
        });


    }




}