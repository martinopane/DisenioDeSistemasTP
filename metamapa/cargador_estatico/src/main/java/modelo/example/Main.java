package modelo.example;

import control.EstaticaController;
import io.javalin.Javalin;
import io.javalin.plugin.bundled.RouteOverviewPlugin;
import modelo.Conversor;
import modelo.ConversorCSV;
import persistencia.HechoDTO; // Importar el DTO

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Conversor conversor = new ConversorCSV();
        String rutaArchivo = "data/desastres_tecnologicos_argentina.csv";

        // El conversor ahora devuelve DTOs
        ArrayList<HechoDTO> hechos = conversor.convertirHechos(rutaArchivo);
        System.out.println("Hechos cargados en memoria (como DTOs): " + hechos.size());

        EstaticaController controller = new EstaticaController(hechos);

        String clientUrl = System.getenv("CLIENT_URL");

        Javalin api = Javalin.create(javalinConfig -> {
            javalinConfig.plugins.enableCors(cors -> cors.add(it -> {
                it.allowHost(clientUrl);
                it.allowCredentials = true;
            }));
            javalinConfig.plugins.register(new RouteOverviewPlugin("/"));
        }).start(8084);

        api.before(ctx -> {
            ctx.header("Access-Control-Allow-Origin", clientUrl);
            ctx.header("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS");
            ctx.header("Access-Control-Allow-Headers", "Content-Type,Authorization");
            ctx.header("Access-Control-Allow-Credentials", "true");
        });

        api.options("/*", ctx -> {
            ctx.status(204);
        });



        controller.addRoutes(api);
    }
}