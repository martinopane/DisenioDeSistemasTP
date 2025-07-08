package clases.Colecciones;

import clases.Fuentes.Fuente;

import java.util.ArrayList;

public class Agregador {
    private ArrayList<Hecho> hechos;
    private ArrayList<Fuente> fuentes;
    private Filtrador filtrador;
    private static Agregador instancia;

    private Agregador() {
        this.hechos = null;
        this.fuentes = null;
        this.filtrador = Filtrador.getInstancia();
    }

    public ArrayList<Hecho> getHechos() {
        return hechos;
    }

    public void setHechos(ArrayList<Hecho> hechos) {
        this.hechos = hechos;
    }

    public ArrayList<Fuente> getFuentes() {
        return fuentes;
    }

    public void setFuentes(ArrayList<Fuente> fuentes) {
        this.fuentes = fuentes;
    }

    public Filtrador getFiltrador() {
        return filtrador;
    }

    public void setFiltrador(Filtrador filtrador) {
        this.filtrador = filtrador;
    }

    public static Agregador getInstancia(){
        if(instancia == null){
            instancia = new Agregador();
        }
        return instancia;
    }
}
