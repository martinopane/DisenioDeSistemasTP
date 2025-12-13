package presentacion.Api.publica;

import io.javalin.Javalin;
import io.javalin.http.Context;
import modelo.Colecciones.Fuentes.Fuente;
import persistencia.RepositorioFuentes;

import java.util.ArrayList;
import java.util.List;

public class FuenteController {
    public static void addRoutes(Javalin app) {
        app.get("/api/fuentes", FuenteController::consultarFuentesHandler);
    }

    private static void consultarFuentesHandler(Context ctx) {
        List<Fuente> fuentes = RepositorioFuentes.get().findAll();
        List<FuenteDTO> fuentesDTOs = fuentes.stream().map(fuente ->
                    new FuenteDTO(fuente.getId(), fuente.getUrl(), fuente.getTipoFuente())
        ).toList();
        ctx.json(fuentesDTOs);
    }
}
