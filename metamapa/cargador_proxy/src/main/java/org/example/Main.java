package org.example;

import io.javalin.Javalin;
import io.javalin.plugin.bundled.RouteOverviewPlugin;

public class Main {
    public static void main(String[] args) {
        Javalin api = Javalin.create(javalinConfig -> {
                            javalinConfig.plugins.enableCors(cors -> {
                                cors.add(it -> it.anyHost());
                            }); // para poder hacer requests de un dominio a otro

                            javalinConfig.plugins.register(new RouteOverviewPlugin("/"));

                            javalinConfig.staticFiles.add("/static"); //recursos estaticos (HTML, CSS, JS, IMG)
                        }
                )
                //.get("/", ctx -> ctx.result("Hello World"))
                .start(System.getenv("PUBLIC_API_PORT") != null ? Integer.parseInt(System.getenv("PUBLIC_API_PORT")) : 8080);

        Control.ProxyController.addRoutes(api);
    }
}