package modelo.Agregador;

import modelo.Criterios.Filtrador;
import modelo.Colecciones.Hecho;

import java.util.ArrayList;
import java.util.TimerTask;

public class Agregador extends TimerTask {
    private ArrayList<Hecho> hechos;
    private Filtrador filtrador;
    private static Agregador instancia;
    private ConexionCargadores conexionCargadores;

    private Agregador(){
        hechos = new ArrayList<Hecho>();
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

    public ArrayList<Hecho> getHechos() {
        return hechos;
    }

    public void setHechos(ArrayList<Hecho> hechos) {
        this.hechos = hechos;
    }

    @Override
    public void run(){
        // --- ¡CAMBIO AQUÍ! ---
        // Llamamos al nuevo método que carga TODAS las fuentes
        TareasDeCarga.ejecutarCargas();
    }
}