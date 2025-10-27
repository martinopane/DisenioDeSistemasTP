package Control;

import Logica.Cargador;
import Modelo.Hecho;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.javalin.Javalin;
import io.javalin.http.Context;

import javax.xml.crypto.Data;
import java.util.Date;
import java.util.List;


public class ProxyController {
    public static void addRoutes(Javalin app) {
        app.get("/", ctx -> {});
    }

    public static void consultarHechosHandler(Context ctx) throws JsonProcessingException {
        Cargador cargador = new Cargador("da", null);
        List<Hecho> hechos = cargador.devolverHechos();
    }
}
