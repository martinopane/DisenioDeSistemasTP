package modelo;


import org.intellij.lang.annotations.Identifier;
import persistencia.Hecho;

import java.util.ArrayList;
import java.util.Date;

import java.util.List;
import javax.persistence.Entity;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;


@Entity
public class Cargador {
    @Id
    @GeneratedValue
    private ConexionFileServer conexionFileServer;
    private ArrayList<Dataset> datasetsProcesados;
    private Date fechaUltimaConsulta;

    /* ---- CONSTRUCTOR, SETTERS, GETTERS ---- */

    public Cargador() {

    }

    public ConexionFileServer getConexionFileServer() {
        return conexionFileServer;
    }

    public void setConexionFileServer(ConexionFileServer conexionFileServer) {
        this.conexionFileServer = conexionFileServer;
    }

    public ArrayList<Dataset> getDatasetsProcesados() {
        return datasetsProcesados;
    }

    public void setDatasetsProcesados(ArrayList<Dataset> datasetsProcesados) {
        this.datasetsProcesados = datasetsProcesados;
    }

    public Date getFechaUltimaConsulta() {
        return fechaUltimaConsulta;
    }

    public void setFechaUltimaConsulta(Date fechaUltimaConsulta) {
        this.fechaUltimaConsulta = fechaUltimaConsulta;
    }

    /* --------------------------------------- */

    public void cargarDataset(String nombre){
        conexionFileServer.agregarDataset(nombre);
    }

    public ArrayList<Hecho> obtenerHechos(){
        ArrayList<Hecho> ultimosHechos = new ArrayList<>();
        for (String dataset : conexionFileServer.ultimosDatasets(fechaUltimaConsulta)){
            ultimosHechos.addAll(conexionFileServer.descargarDataset(dataset));
        }
        return ultimosHechos;
    }
}
