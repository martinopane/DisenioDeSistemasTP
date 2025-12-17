package org.example;

import Modelo.*;
import Persistencia.*;
import Persistencia.Repositorios.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.deser.impl.ReadableObjectId;
import io.javalin.Javalin;
import io.javalin.plugin.bundled.RouteOverviewPlugin;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import presentacion.EstadisticasController;

import java.util.*;

public class Main {
    public static void main(String[] args) throws JsonProcessingException, InterruptedException {
        Importador importador = new Importador();

        String enableEstadisticas = System.getenv("STATISTICS_TIMER_ENABLE");
        if (enableEstadisticas != null && Set.of("true", "1", "yes").contains(enableEstadisticas.toLowerCase())) {

            String delayEnv = System.getenv("STATISTICS_TIMER_DELAY");
            String periodEnv = System.getenv("STATISTICS_TIMER_PERIOD");
            System.out.println("⏲️ [TIMER] Iniciando tareas periódicas de Estadisticas. Delay: " + delayEnv + " ms, Periodo: " + periodEnv + " ms");

            Timer timer = new Timer();
            GeneradorEstadisticas generador = new GeneradorEstadisticas();
            long delay = Long.parseLong(delayEnv);
            long period = Long.parseLong(periodEnv);
            timer.scheduleAtFixedRate(generador, delay, period);
        }

        BDUtils.getEntityManagerFactory();

        String clientUrl = System.getenv("CLIENT_URL");
        String statisticsUrl = System.getenv("STATISTICS_URL");

        Javalin app = Javalin.create(
                        javalinConfig -> {
                            javalinConfig.plugins.enableCors(cors -> {
                                cors.add(cfg -> {
                                    cfg.allowHost(clientUrl);
                                    cfg.allowHost(statisticsUrl);
                                    cfg.allowCredentials = true;
                                });
                            });
                            javalinConfig.plugins.register(new RouteOverviewPlugin("/"));
                        }
                )
                .start(Integer.parseInt(System.getenv("STATISTICS_API_PORT")));


        EstadisticasController.addRoutes(app);

        /*Importador i = new Importador();
        List<Hecho> hechos = i.realizarImportacion();

        for (Hecho h : hechos) {
            System.out.println("Categoria" + h.getCategoria().getNombre());
            System.out.println("Provincia: " + h.getProvincia().getNombre());
        }*/

        GeneradorEstadisticas g = new GeneradorEstadisticas();
        g.run();

        /*GeneradorEstadisticas generador = new GeneradorEstadisticas();

        List<Hecho> hechosPrueba = new ArrayList<>();

        Provincia cordoba = new Provincia("Cordoba");
        Categoria categoria1 = new Categoria("Cat1");
        Categoria categoria2 = new Categoria("Cat2");
        Categoria categoria3 = new Categoria("Cat1");

        Coleccion coleccion1 = new Coleccion("Colec1", "ndandioaond");
        Coleccion coleccion2 = new Coleccion("Colec2", "okpgrdpogkrdp");

        Calendar calendar = Calendar.getInstance();
        calendar.set(2018, 11, 31, 2, 59, 59);
        Date fecha1 = calendar.getTime();
        calendar.set(2019, 11, 31, 3, 59, 59);
        Date fecha2 = calendar.getTime();

        Hecho hecho = new Hecho(new Provincia("Buenos Aires"), categoria1, fecha1);
        hecho.getColecciones().add(coleccion1);
        hecho.getColecciones().add(coleccion2);

        Hecho hecho2 = new Hecho(new Provincia("Cordoba"), categoria1, fecha1);
        hecho2.getColecciones().add(coleccion1);

        Hecho hecho3 = new Hecho(new Provincia("Buenos Aires"), categoria2, fecha2);
        hecho3.getColecciones().add(coleccion2);

        Hecho hecho4 = new Hecho(new Provincia("Neuquen"), categoria1, fecha1);
        hecho3.getColecciones().add(coleccion2);

        Hecho hecho5 = new Hecho(new Provincia("Buenos Aires"), categoria3, fecha2);

        hechosPrueba.add(hecho);
        hechosPrueba.add(hecho2);
        hechosPrueba.add(hecho3);
        hechosPrueba.add(hecho4);

        System.out.println("-------------- EMPEZANDO PROCESO :) --------------");

        generador.generarEstadisticas(hechosPrueba);

        System.out.println("--- Segunda tanda de estadisticicas ---");

        List<Hecho> hechos2 = new ArrayList<>();
        hechos2.add(hecho5);

        generador.generarEstadisticas(hechos2);

        System.out.println("-------------- PROCESO FINALIZADO :) --------------");*/
    }
}