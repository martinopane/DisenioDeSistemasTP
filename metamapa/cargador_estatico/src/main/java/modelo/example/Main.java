package modelo.example;

import io.javalin.Javalin;
import io.javalin.plugin.bundled.RouteOverviewPlugin;
import modelo.Conversor;
import modelo.ConversorCSV;
import persistencia.Hecho;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Conversor conversor = new ConversorCSV();

        String urlArchivo = "/app/data/desastres_tecnologicos_argentina.csv";

        ArrayList hechos = conversor.convertirHechos(urlArchivo);

        System.out.println(hechos.size());

        hechos.forEach(System.out::println);

        Javalin api = Javalin.create(javalinConfig -> {
            javalinConfig.plugins.enableCors(cors -> {
                cors.add(it -> it.anyHost());
            });

            javalinConfig.plugins.register(new RouteOverviewPlugin("/"));

            javalinConfig.staticFiles.add("/static");
        }).start(8082);
    }
}
