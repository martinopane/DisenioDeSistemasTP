package org.example;

import java.util.Timer;

import presentacion.api.HechoController;
import io.javalin.Javalin;
import modelo.Agregador.Agregador;
import presentacion.api.ColeccionController;
import io.javalin.plugin.bundled.RouteOverviewPlugin;
import modelo.Colecciones.Agregador;

public class Main {
    public static void main(String[] args) {
        Timer timer = new Timer();
        Agregador agregador = Agregador.getInstancia();
        timer.scheduleAtFixedRate(agregador, 0, 3600000);

        Javalin api_publica = Javalin.create(javalinConfig -> {
                            javalinConfig.plugins.enableCors(cors -> {
                                cors.add(it -> it.anyHost());
                            }); // para poder hacer requests de un dominio a otro

                            javalinConfig.plugins.register(new RouteOverviewPlugin("/"));

                            javalinConfig.staticFiles.add("/"); //recursos estaticos (HTML, CSS, JS, IMG)
                        }
                )
                //.get("/", ctx -> ctx.result("Hello World"))
                .start(8080);

        presentacion.api.publica.ColeccionController.addRoutes(api_publica);
        presentacion.api.publica.HechoController.addRoutes(api_publica);

        Javalin api_administrativa = Javalin.create(javalinConfig -> {
                            javalinConfig.plugins.enableCors(cors -> {
                                cors.add(it -> it.anyHost());
                            }); // para poder hacer requests de un dominio a otro

                            javalinConfig.plugins.register(new RouteOverviewPlugin("/"));

                            javalinConfig.staticFiles.add("/"); //recursos estaticos (HTML, CSS, JS, IMG)
                        }
                )
                //.get("/", ctx -> ctx.result("Hello World"))
                .start(8090);

        presentacion.api.administrativa.ColeccionController.addRoutes(api_administrativa);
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