package org.example;

import Modelo.*;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws JsonProcessingException, InterruptedException {
        Scanner sc = new Scanner(System.in);
        Importador importador = new Importador();

        //TimeUnit.SECONDS.sleep(3600);
        List<Hecho> hechosPrueba = importador.importarHechos();

        System.out.println(hechosPrueba.size());

        for(Hecho h : hechosPrueba){
            System.out.println(h.getCategoria());
        }
    // Esta línea causaba el error en Docker porque no hay entrada de teclado.
       // sc.nextLine();
    }
}