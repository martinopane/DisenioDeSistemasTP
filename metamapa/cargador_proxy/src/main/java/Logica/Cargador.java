package Logica;

import Modelo.Hecho;
import Persistencia.FuenteIntegrada;
import Persistencia.PersistenciaJSON;
import Persistencia.TipoFuente;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.ArrayList;
import java.util.Date;

public class Cargador {
     private Date fechaUltimaConsulta;
     private ArrayList<Integracion> integraciones;

     public ArrayList<Hecho> devolverHechos() throws JsonProcessingException {
         ArrayList<Hecho> hechos = new ArrayList<>();

         actualizarIntegraciones();

         for (Integracion integracion : integraciones) {
             hechos.addAll(integracion.importarHechos());
         }

         return hechos;
     }

     public void actualizarIntegraciones(){
         integraciones = new ArrayList<>();

         ArrayList<FuenteIntegrada> fuenteIntegraciones = (ArrayList<FuenteIntegrada>) PersistenciaJSON.leer();
         ArrayList<Integracion> integracionesActuales = new ArrayList<>();

         for (FuenteIntegrada fuente : fuenteIntegraciones) {
             Integracion integracion = new Integracion(fuente.getUrl());
             if(fuente.getTipo() == TipoFuente.METAMAPA){
                 integracion.setTipoIntegracion(new FuenteMetaMapa());
             }
             else{
                 integracion.setTipoIntegracion(new FuenteDemo());
             }
             integracionesActuales.add(integracion);
         }
         setIntegraciones(integracionesActuales);
     }

    /* ---- CONSTRUCTORES, GETTERS Y SETTERS ---- */

    public Cargador(Date fechaUltimaConsulta) {
        this.fechaUltimaConsulta = fechaUltimaConsulta;
    }

    public Date getFechaUltimaConsulta() {
        return fechaUltimaConsulta;
    }

    public void setFechaUltimaConsulta(Date fechaUltimaConsulta) {
        this.fechaUltimaConsulta = fechaUltimaConsulta;
    }

    public ArrayList<Integracion> getIntegraciones() {
        return integraciones;
    }

    public void setIntegraciones(ArrayList<Integracion> integraciones) {
        this.integraciones = integraciones;
    }

    /* ------------------------------------------ */
}


