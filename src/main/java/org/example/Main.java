package org.example;


import clases.Fuentes.DatasetCSV;
import clases.Colecciones.Hecho;

import api.HechoController;

import io.javalin.Javalin;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        Javalin app = Javalin.create(javalinConfig -> {
                        javalinConfig.plugins.enableCors(cors -> {
                            cors.add(it -> it.anyHost());
                        }); // para poder hacer requests de un dominio a otro

                        javalinConfig.staticFiles.add("/"); //recursos estaticos (HTML, CSS, JS, IMG)
                    }
            )
            .get("/", ctx -> ctx.result("Hello World"))
            .start(8080);

        HechoController.addRoutes(app);

        DatasetCSV dataset = new DatasetCSV();
            List<Hecho> hechosImprimir = dataset.importarHechos("src/main/java/clases/desastres_naturales_argentina.csv");

        for (Hecho hecho : hechosImprimir) {
            System.out.println("Título: " + hecho.getTitulo());
            System.out.println("Descripción: " + hecho.getDescripcion());
            System.out.println("Categoría: " + hecho.getCategoria().getNombre());
            System.out.println("Ubicación: " + hecho.getUbicacion().getLatitud() + ", " + hecho.getUbicacion().getLongitud());
            System.out.println("Fecha del Hecho: " + hecho.getFechaHecho());
            System.out.println("-----------------------------");
        }
    }

}