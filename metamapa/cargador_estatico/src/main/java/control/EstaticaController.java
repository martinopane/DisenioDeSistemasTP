package control;

import io.javalin.Javalin;
import io.javalin.http.Context;
import persistencia.HechoDTO; // Importar el DTO
import java.util.ArrayList;

public class EstaticaController {
    // El controlador ahora maneja una lista de DTOs
    private final ArrayList<HechoDTO> hechosCargados;

    public EstaticaController(ArrayList<HechoDTO> hechos) {
        this.hechosCargados = hechos;
    }

    public void getHechosHandler(Context ctx) {
        ctx.json(this.hechosCargados);
    }

    public void addRoutes(Javalin app) {
        app.get("/hechos", this::getHechosHandler);
    }
}