package org.example;

import io.javalin.Javalin;
import io.javalin.plugin.bundled.RouteOverviewPlugin;
import persistencia.JPAUtil;
import presentacion.Api.HechoController;

public class Main {
    public static void main(String[] args) {


        JPAUtil.getEntityManagerFactory();


        Javalin app = Javalin.create(javalinConfig -> {
                            javalinConfig.plugins.enableCors(cors -> {
                                cors.add(it -> it.anyHost());
                            });
                            javalinConfig.plugins.register(new RouteOverviewPlugin("/"));
                        }
                )
                .start(Integer.parseInt(System.getenv("DYNAMIC_API_PORT")));

        System.out.println("Servidor Cargador Dinámico iniciado en puerto " + System.getenv("DYNAMIC_API_PORT"));


        HechoController.addRoutes(app);

    }
}