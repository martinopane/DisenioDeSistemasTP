package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
// --- IMPORTACIONES AÑADIDAS ---
import java.util.Timer;
import modelo.Agregador.Agregador;
// --- FIN IMPORTACIONES ---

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
            System.out.println("Ciudad: " + ubicacion.getCiudad());

        } catch (Exception e) {
            System.err.println("Error durante el test de Nominatim:");
            e.printStackTrace();
        }
        System.out.println("--- FIN TEST DE UBICACION ---");
        // ----- FIN: CÓDIGO DE PRUEBA TEMPORAL -----
        */

        if (args.length > 0 && args[0].equalsIgnoreCase("--leer_fuentes_disponibles")) {
            JPAUtil.getEntityManagerFactory();
            TareasDeCarga.ejecutarCargas();
            return;
        }
        Javalin api_publica = Javalin.create(
                        javalinConfig -> {
                            javalinConfig.plugins.enableCors(cors -> {
                                cors.add(corsConfig -> {
                                    corsConfig.anyHost();
                                });
                            });
                            javalinConfig.plugins.register(new RouteOverviewPlugin("/routes")); // Agrega el plugin de rutas
                            javalinConfig.staticFiles.add("/static"); //recursos estaticos (HTML, CSS, JS, IMG)
                        }
                )
                //.get("/", ctx -> ctx.result("Hello World"))
                .start(System.getenv("PUBLIC_API_PORT") != null ? Integer.parseInt(System.getenv("PUBLIC_API_PORT")) : 8080);

        Javalin api_administrativa = Javalin.create(
                        javalinConfig -> {
                            javalinConfig.plugins.enableCors(cors -> {
                                cors.add(corsConfig -> {
                                    corsConfig.anyHost();
                                });
                            });
                            javalinConfig.plugins.register(new RouteOverviewPlugin("/routes")); // Agrega el plugin de rutas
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


        // Programar la tarea del Agregador para que se ejecute periódicamente
        System.out.println("Programando Tarea de Agregación...");
        Timer timer = new Timer(true); // true para que sea un hilo "daemon"
        Agregador tareaAgregador = Agregador.getInstancia();

        // Definimos el delay inicial y el período
        long delayInicial = 10000; // 10 segundos (para dar tiempo a que JPA y el server inicien)
        long periodo = 3000;     // 5 minutos (5 * 60 * 1000 = 300,000 ms)

        // Programar la tarea:
        // Se ejecutará por primera vez después de 'delayInicial'
        // y luego se repetirá cada 'periodo'.
        timer.scheduleAtFixedRate(tareaAgregador, delayInicial, periodo);

        System.out.println("Tarea de Agregación programada. Primera ejecución en 10 segundos, luego cada 5 minutos.");
        // --- FIN CÓDIGO AÑADIDO ---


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