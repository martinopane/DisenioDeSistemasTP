package control;

import io.javalin.Javalin;
import io.javalin.http.Context;

public class EstaticaController {
    public static void addRoutes(Javalin app) {
        app.get("/hechos", EstaticaController::obtenerHechosHandler);
    }

    public static void obtenerHechosHandler(Context ctx){
        ctx.status(200);
        ctx.json(RepositorioHechos.get().obtenerHechos());
    }
}
