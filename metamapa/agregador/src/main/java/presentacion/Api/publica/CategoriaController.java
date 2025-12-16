package presentacion.Api.publica;

import io.javalin.Javalin;
import io.javalin.http.Context;
import persistencia.RepositorioCategorias;
import modelo.Colecciones.Categoria;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CategoriaController {

    public static void addRoutes(Javalin app) {
        app.get("/api/categorias", CategoriaController::buscarCategoriasHandler);
    }

    private static void buscarCategoriasHandler(Context ctx) {
        String query = ctx.queryParam("q");
        List<Categoria> categorias;

        if (query != null && !query.trim().isEmpty()) {
            categorias = RepositorioCategorias.getInstancia().buscarPorNombreParcial(query);
        } else {

            categorias = new ArrayList<>(RepositorioCategorias.getInstancia().findAllAsMap().values());
        }


        List<String> nombres = categorias.stream()
                .map(Categoria::getNombre)
                .distinct()
                .sorted()
                .limit(10)
                .collect(Collectors.toList());

        ctx.json(nombres);
    }
}