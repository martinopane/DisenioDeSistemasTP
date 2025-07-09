package clases.Colecciones;

import clases.Fuentes.Fuente;

import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public class Agregador extends TimerTask {
    private ArrayList<Hecho> hechos;
    private ArrayList<Fuente> fuentesDisponibles;
    private Filtrador filtrador;
    private static Agregador instancia;

    private Agregador(){
        hechos = new ArrayList<Hecho>();
        fuentesDisponibles = new ArrayList<Fuente>();
        filtrador = Filtrador.getInstancia();
    }

    public static Agregador getInstancia(){
        if(instancia == null){
            instancia = new Agregador();
        }

        return instancia;
    }


    public void run(){
        for (Fuente f : fuentesDisponibles) {
            ArrayList<Hecho> hechosFuente = f.importarHechos(null);
            for(Hecho h : hechosFuente){
                hechos.add(h);
            }
        }
    }
}
