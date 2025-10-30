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
        app.get("/hechos", ProxyController::consultarHechosHandler); //obtener todos los hechos
        app.get("/fuentes", ProxyController::consultarFuentesHandler); //ver las integraciones
        app.post("/fuentes", ProxyController::cargarFuenteHandler); //cargar una integracion nueva
        app.delete("/fuentes", ProxyController::eliminarFuente); //borrar una integracion
    }

    public static void consultarHechosHandler(Context ctx) throws JsonProcessingException {
        Cargador cargador = new Cargador( null);
        List<Hecho> hechos = cargador.devolverHechos();
        ctx.json(hechos);
    }

    public static void cargarFuenteHandler(Context ctx)  {
        String body = ctx.body();
        FuenteIntegrada fuente = ctx.bodyAsClass(FuenteIntegrada.class);
        PersistenciaJSON.guardar(fuente);
        ctx.status(200);
    }

    public static void consultarFuentesHandler(Context ctx)  {
        ctx.json(PersistenciaJSON.leer());
    }

    public static void eliminarFuente(Context ctx)  {
        String nombre = ctx.pathParam("nombre");
        PersistenciaJSON.eliminar(nombre);
        ctx.status(200);
    }
}
