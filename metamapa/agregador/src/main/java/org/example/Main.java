package org.example;

import java.util.Timer;
import jakarta.persistence.EntityManager;


import io.javalin.Javalin;
import io.javalin.json.JavalinJackson;
import modelo.Agregador.Agregador;
import io.javalin.plugin.bundled.RouteOverviewPlugin;
import persistencia.*;

import presentacion.api.publica.HechoController;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;



public class Main {
    public static void main(String[] args) {


        Timer timer = new Timer();
        Agregador agregador = Agregador.getInstancia();
        timer.scheduleAtFixedRate(agregador, 0, 3600000);



        //EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("db_metamapa");
        //EntityManager entityManager = entityManagerFactory.createEntityManager();

        //RepositorioHechos repositorioHechos = RepositorioHechos.get();
        //RepositorioFuentes repositorioFuentes = RepositorioFuentes.get();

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

        JPAUtil.getEntityManagerFactory();
        //Incializa la bd sin el init de sql asi da el orden a tiempo del agregador cree hibernate y levante bd sql
        DataSeeder.seedIfEmpty();




        //  HechoController.addRoutes(api_publica);
        //presentacion.api.administrativa.ConsensoController.addRoutes(api_administrativa);
        //presentacion.api.administrativa.SolicitudController.addRoutes(api_administrativa);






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