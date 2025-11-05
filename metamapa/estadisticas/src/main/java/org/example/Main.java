package org.example;

import Modelo.*;
import Persistencia.*;
import Persistencia.Repositorios.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.persistence.EntityManager;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws JsonProcessingException, InterruptedException {
        Scanner sc = new Scanner(System.in);
        Importador importador = new Importador();

        /*
        Timer timer = new Timer();
        GeneradorEstadisticas generador = new GeneradorEstadisticas();
        timer.scheduleAtFixedRate(generador, 180000, 3600000);*/
        //BDUtils.getEntityManagerFactory();

        GeneradorEstadisticas generador = new GeneradorEstadisticas();

        List<Hecho> hechosPrueba = new ArrayList<Hecho>();

        Provincia cordoba = new Provincia("Cordoba");
        Categoria categoria1 = new Categoria("Cat1");
        Categoria categoria2 = new Categoria("Cat2");

        Calendar calendar = Calendar.getInstance();
        calendar.set(2018, 11, 31, 59, 59, 59);
        Date fecha1 = calendar.getTime();
        calendar.set(2019, 11, 31, 49, 59, 59);
        Date fecha2 = calendar.getTime();

        Hecho hecho = new Hecho("Buenos Aires", categoria1, fecha1,true);
        hecho.getColecciones().add("Coleccion1");
        hecho.getColecciones().add("Coleccion2");

        Hecho hecho2 = new Hecho("Buenos Aires", categoria2, fecha2,false);
        hecho2.getColecciones().add("Coleccion1");

        hechosPrueba.add(hecho);
        hechosPrueba.add(hecho2);

        /*categoria2.setProvinciaMasReportada(cordoba);
        categoria1.setProvinciaMasReportada(cordoba);

        EntityManager em = BDUtils.getEntityManager();
        em.getTransaction().begin();

        List<Provincia> provincias = em.createQuery("from Provincia", Provincia.class).getResultList();

        System.out.println(provincias.size());

        em.persist(categoria1.getProvinciaMasReportada());
        em.persist(categoria1);

        Provincia persistida = null;

        for(Provincia provincia : provincias) {
            System.out.println(provincia.getNombre());
        }
        categoria2.setProvinciaMasReportada(persistida);
        em.persist(categoria2);

        em.getTransaction().commit();*/

        /*Provincia provincia1 = new Provincia("Buenos Aires");
        Provincia provincia2 = new Provincia("Buenos Aires");

        RepositorioProvincias.get().saveOrGetProvincia(provincia1);
        Provincia provincia3 = RepositorioProvincias.get().saveOrGetProvincia(provincia2);

        System.out.println("Provincia 3: " + provincia3.getNombre());
        System.out.println("Provincia 3: " + provincia3.getId());*/

        generador.generarEstadisticas(hechosPrueba);
    }
}