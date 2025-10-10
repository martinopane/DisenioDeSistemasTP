package modelo.Agregador;

import modelo.Criterios.Filtrador;
import modelo.Colecciones.Hecho;


import java.util.ArrayList;
import java.util.TimerTask;

import java.util.List;
import javax.persistence.Entity;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Agregador extends TimerTask {
    @Id
    @GeneratedValue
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

    public void run(){
        ArrayList<Hecho> hechosFuente = conexionCargadores.obtenerHechosEstatica();
        for(Hecho h : hechosFuente){
            hechos.add(h);
        }
    }
}
