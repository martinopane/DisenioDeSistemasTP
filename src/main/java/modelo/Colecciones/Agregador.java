package modelo.Colecciones;

import modelo.Fuentes.Fuente;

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


    public Filtrador getFiltrador() {
        return filtrador;
    }

    public void setFiltrador(Filtrador filtrador) {
        this.filtrador = filtrador;
    }

    public ArrayList<Fuente> getFuentesDisponibles() {
        return fuentesDisponibles;
    }

    public void setFuentesDisponibles(ArrayList<Fuente> fuentesDisponibles) {
        this.fuentesDisponibles = fuentesDisponibles;
    }

    public ArrayList<Hecho> getHechos() {
        return hechos;
    }

    public void setHechos(ArrayList<Hecho> hechos) {
        this.hechos = hechos;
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
