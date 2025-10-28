package org.example;

import io.javalin.Javalin;
import io.javalin.plugin.bundled.RouteOverviewPlugin;


public class Main {
    public static void main(String[] args) {


        Javalin app = Javalin.create(javalinConfig -> {
                            javalinConfig.plugins.enableCors(cors -> {
                                cors.add(it -> it.anyHost());
                            });
                            javalinConfig.plugins.register(new RouteOverviewPlugin("/"));
                        }
                )
                .start(System.getenv("CARGADOR_DINAMICO_PORT") != null
                        ? Integer.parseInt(System.getenv("CARGADOR_DINAMICO_PORT"))
                        : 8083);

        System.out.println("Servidor Cargador Dinámico iniciado en puerto 8083.");


        app.get("/", ctx -> ctx.result("Servidor Cargador Dinámico funcionando!"));


    }
}