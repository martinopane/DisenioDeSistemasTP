package org.example;

import Modelo.*;
import Persistencia.BDUtils;
import Persistencia.DataSeeder;
import Persistencia.Repositorios.RepositorioCategorias;
import Persistencia.Repositorios.RepositorioColecciones;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.List;
import java.util.Scanner;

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

        BDUtils.getEntityManagerFactory();
        DataSeeder.seedIfEmpty();

        Categoria categoria = RepositorioCategorias.get().findById(0);
        Coleccion coleccion = RepositorioColecciones.get().findById(0);

        System.out.println("Categoria: " + categoria.getNombre());
        System.out.println("Coleccion: " + coleccion.getHandle());


    }
}