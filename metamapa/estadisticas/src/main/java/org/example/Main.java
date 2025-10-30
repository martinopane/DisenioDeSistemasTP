package org.example;

import Modelo.*;
import Persistencia.*;
import Persistencia.Repositorios.*;

import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.List;
import java.util.Scanner;
import java.util.Timer;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws JsonProcessingException, InterruptedException {
        Scanner sc = new Scanner(System.in);
        Importador importador = new Importador();

        //TimeUnit.SECONDS.sleep(3600);

        /*
        Timer timer = new Timer();
        GeneradorEstadisticas generador = new GeneradorEstadisticas();
        timer.scheduleAtFixedRate(generador, 180000, 3600000);*/

        BDUtils.getEntityManagerFactory();

        GeneradorEstadisticas generador = new GeneradorEstadisticas();
        generador.generarEstadisticas();



        //DataSeeder.seedIfEmpty();
    }
}