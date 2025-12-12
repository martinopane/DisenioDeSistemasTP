package control;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.http.UploadedFile;
import modelo.ConversorCSV;
import org.apache.commons.io.FileUtils;
import persistencia.HechoDTO; // Importar el DTO

import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class EstaticaController {
    // El controlador ahora maneja una lista de DTOs
    private final ArrayList<HechoDTO> hechosCargados;

    public EstaticaController(ArrayList<HechoDTO> hechos) {
        this.hechosCargados = hechos;
    }

    public void addRoutes(Javalin app) {
        app.get("/hechos", this::getHechosHandler);
        app.get("/datasets", this::getDatasetsHandler);
        app.get("/datasets/{nombreArchivo}", this::getHechosDatasetHandler);
        app.post("/datasets", this::agregarDatasetHandler);
    }

    public void getHechosHandler(Context ctx) {
        ctx.json(this.hechosCargados);
    }

    public void getHechosDatasetHandler(Context ctx) {
        String nombreArchivo = ctx.pathParam("nombreArchivo");
        ConversorCSV conversorCSV = new ConversorCSV();
        ArrayList<HechoDTO> hechos = conversorCSV.convertirHechos(nombreArchivo);
        ctx.json(hechos);
    }

    public void agregarDatasetHandler(Context ctx) {
        List<UploadedFile> files = ctx.uploadedFiles("archivos");
        files.forEach(file -> {
            try(InputStream stream = file.content()){
                File archivo = new File("/app/datasets/" + file.filename());
                FileUtils.copyInputStreamToFile(stream, archivo);
                ctx.status(200).result("Dataset agregado con exito: " + file.filename());
            } catch (Exception e) {
                e.printStackTrace();
                ctx.status(500).result("Error cargando dataset: " + file.filename());
            }
        });
    }

    public void getDatasetsHandler(Context ctx) {
        List<String> fileNames = new ArrayList<>();

        File directory = new File("/app/datasets");

        for (File file : Objects.requireNonNull(directory.listFiles())) {
            fileNames.add(file.getName());
        }

        ctx.json(fileNames);
    }
}