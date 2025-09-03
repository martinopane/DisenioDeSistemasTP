package modelo;


import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

public class Cargador {
    private Conversor conversor;
    private ConexionFileServer conexionFileServer;
    private ArrayList<Dataset> datasetsProcesados;
    private Date fechaUltimaConsulta;

    /* ---- CONSTRUCTOR, SETTERS, GETTERS ---- */

    public Cargador() {
        conversor = new Conversor();
    }

    public Conversor getConversor() {
        return conversor;
    }

    public void setConversor(Conversor conversor) {
        this.conversor = conversor;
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

    public void cargarDataset(){

    }

    public void obtenerHechos(){

    }
}
