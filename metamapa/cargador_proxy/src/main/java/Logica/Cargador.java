package Logica;

import Modelo.Hecho;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.ArrayList;
import java.util.Date;

public class Cargador {
     private String id;
     private Date fechaUltimaConsulta;
     private FuenteDemo demo;
     private FuenteMetaMapa metaMapa;
     private ArrayList<FuenteIntegrada> fuentes;


     public ArrayList<Hecho> devolverHechos() throws JsonProcessingException {
         ArrayList<Hecho> hechos = new ArrayList<>();
         for(FuenteIntegrada f : fuentes){
             if(f.getTipo() == TipoFuente.DEMO){
                 hechos.addAll(demo.importarHechos(f.getUrl()));
             }
             else {
                 hechos.addAll(metaMapa.importarHechos(f.getUrl()));
             }
         }
         return hechos;
     }

    /* ---- CONSTRUCTORES, GETTERS Y SETTERS ---- */

    public Cargador(String id, Date fechaUltimaConsulta) {
        this.id = id;
        this.fechaUltimaConsulta = fechaUltimaConsulta;
        metaMapa = new FuenteMetaMapa();
        demo = new FuenteDemo();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getFechaUltimaConsulta() {
        return fechaUltimaConsulta;
    }

    public void setFechaUltimaConsulta(Date fechaUltimaConsulta) {
        this.fechaUltimaConsulta = fechaUltimaConsulta;
    }

    public FuenteDemo getDemo() {
        return demo;
    }

    public void setDemo(FuenteDemo demo) {
        this.demo = demo;
    }

    public FuenteMetaMapa getFuenteMetaMapa() {
        return metaMapa;
    }

    public void setFuenteMetaMapa(FuenteMetaMapa fuenteMetaMapa) {
        this.metaMapa = fuenteMetaMapa;
    }

    /* ------------------------------------------ */
}


