package modelo.example;

import modelo.Conversor;
import modelo.ConversorCSV;
import persistencia.Hecho;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Conversor conversor = new ConversorCSV();

        String urlArchivo = "cargador_estatica/src/main/resources/desastres_tecnologicos_argentina.csv";

        ArrayList hechos = conversor.convertirHechos(urlArchivo);

        System.out.println(hechos.size());

        hechos.forEach(System.out::println);
    }
}
