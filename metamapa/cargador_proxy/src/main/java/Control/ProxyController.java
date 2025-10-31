package Control;

import Logica.Cargador;
import Modelo.Hecho;
import Persistencia.FuenteIntegrada;
import Persistencia.PersistenciaJSON;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.javalin.Javalin;
import io.javalin.http.Context;
import java.util.List;

public class ProxyController {
    public static void addRoutes(Javalin app) {
        app.get("/hechos", ProxyController::consultarHechosHandler);
        app.get("/fuentes", ProxyController::consultarFuentesHandler);
        app.post("/fuentes", ProxyController::cargarFuenteHandler);
        app.delete("/fuentes/{nombre}", ProxyController::eliminarFuente);
    }


    public static void consultarHechosHandler(Context ctx) {

        List<FuenteIntegrada> fuentes = PersistenciaJSON.leer();


        Cargador cargador = new Cargador(fuentes);


        List<Hecho> hechos = cargador.devolverHechos();


        ctx.json(hechos);
    }

    public static void cargarFuenteHandler(Context ctx) {
        FuenteIntegrada fuente = ctx.bodyAsClass(FuenteIntegrada.class);


        List<FuenteIntegrada> fuentes = PersistenciaJSON.leer();


        fuentes.removeIf(f -> f.getUrl().equalsIgnoreCase(fuente.getUrl()));
        fuentes.add(fuente);

        PersistenciaJSON.guardar(fuentes);
        ctx.status(200).json(fuentes);
    }

    public static void consultarFuentesHandler(Context ctx) {
        ctx.json(PersistenciaJSON.leer());
    }

    public static void eliminarFuente(Context ctx) {
        String nombreFuente = ctx.pathParam("nombre");

        List<FuenteIntegrada> fuentes = PersistenciaJSON.leer();


        boolean removed = fuentes.removeIf(f -> f.getUrl().contains(nombreFuente));

        if(removed) {
            PersistenciaJSON.guardar(fuentes);
            ctx.status(200).json(fuentes);
        } else {
            ctx.status(404).result("Fuente no encontrada");
        }

    }
}