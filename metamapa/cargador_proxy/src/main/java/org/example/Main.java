package org.example;

import Control.ProxyController;
import io.javalin.Javalin;
import io.javalin.plugin.bundled.RouteOverviewPlugin;

public class Main {
    public static void main(String[] args) {

        // Obtenemos el puerto de la variable de entorno, si no existe, usamos 8085
        String port = System.getenv("PROXY_API_PORT");
        int apiPort = (port != null) ? Integer.parseInt(port) : 8085;

        Javalin api = Javalin.create(javalinConfig -> {
                            javalinConfig.plugins.enableCors(cors -> {
                                cors.add(it -> it.anyHost());
                            });
                            javalinConfig.plugins.register(new RouteOverviewPlugin("/"));

                        }
                )
                .start(apiPort);

        System.out.println("Servicio Proxy iniciado en el puerto: " + apiPort);


        ProxyController.addRoutes(api);
    }
}