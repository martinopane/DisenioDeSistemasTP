package org.example;

import java.util.Timer;


import io.javalin.Javalin;
import modelo.Agregador.Agregador;
import io.javalin.plugin.bundled.RouteOverviewPlugin;
import modelo.Agregador.TareasDeCarga;
import persistencia.*;


public class Main {
    public static void main(String[] args) {


        // --- LÓGICA DE ARGUMENTOS DE LÍNEA DE COMANDO ---
        if (args.length > 0 && args[0].equalsIgnoreCase("--leer_fuentes_disponibles")) {
            JPAUtil.getEntityManagerFactory();
            TareasDeCarga.ejecutarCargaEstatica();
            return; // Termina la ejecución después de la tarea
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
                //.get("/", ctx -> ctx.result("Hello World"))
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

        presentacion.api.publica.ColeccionController.addRoutes(api_publica);
        presentacion.api.administrativa.ColeccionController.addRoutes(api_administrativa);
        presentacion.api.publica.HechoController.addRoutes(api_publica);

      //old  presentacion.api.publica.CargaController.addRoutes(api_publica);      //Para llamar al endpoint de carga de hechos desde CSV

        JPAUtil.getEntityManagerFactory();
        //Incializa la bd sin el init de sql asi da el orden a tiempo del agregador cree hibernate y levante bd sql
      //  DataSeeder.seedIfEmpty();


        util.PruebaNormalizacion.probarNormalizacionManual();


        /*DatasetCSV dataset = new DatasetCSV();
            List<Hecho> hechosImprimir = dataset.importarHechos("src/main/resources/static/desastres_naturales_argentina.csv");

        for (Hecho hecho : hechosImprimir) {
            System.out.println("Título: " + hecho.getTitulo());
            System.out.println("Descripción: " + hecho.getDescripcion());
            System.out.println("Categoría: " + hecho.getCategoria().getNombre());
            System.out.println("Ubicación: " + hecho.getUbicacion().getLatitud() + ", " + hecho.getUbicacion().getLongitud());
            System.out.println("Fecha del Hecho: " + hecho.getFechaHecho());
            System.out.println("-----------------------------");
        }*/
    }




}