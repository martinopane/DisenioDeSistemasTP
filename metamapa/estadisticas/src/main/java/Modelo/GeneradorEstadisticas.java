package Modelo;

import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.TimerTask;

public class GeneradorEstadisticas extends TimerTask {
    private Importador importador;
    private ConexionBD conexionDB;
    private ArrayList<Categoria> categorias;
    private ArrayList<Coleccion> colecciones;

    @Override
    public void run() {
        try {
            generarEstadisticas();
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public void generarEstadisticas() throws JsonProcessingException {
        importador = new Importador();
        System.out.println("Comenzando Importación.");
        List<Hecho> hechos = importador.importarHechos();

        /*categorias = conexionDB.getCategorias();
        colecciones = conexionDB.getColecciones();*/

        EstadisticasGenerales estadisticasGenerales = new EstadisticasGenerales();

        for (Hecho h : hechos) {
            h.setEsSpam(true);
            estadisticasCategorias(h);
            estadisticasColecciones(h);
            estadisticasGenerales.calcularEstadistica(h);
        }

        System.out.println("Estadisticas generadas.");

        estadisticasGenerales.calcularEstadisticaCategoria(categorias);

        for (Categoria c : categorias) {
            c.setMaximosActuales();
            conexionDB.insertCategoria(c);
        }

        System.out.println("Categorias cargadas.");

        for (Coleccion c : colecciones) {
            c.setMaximosActuales();
            conexionDB.insertColeccion(c);
        }

        System.out.println("Colecciones cargadas.");

        conexionDB.insertarEstadisticasGenerales(estadisticasGenerales);

        System.out.println("Estadisticas generales cargadas.");

        System.out.println("PROCESO FINALIZADO CON EXITO!!!!!.");
    }

    public void estadisticasCategorias(Hecho h) throws JsonProcessingException {
        if(!categorias.contains(h.getCategoria())) {
            categorias.add(h.getCategoria());
        }

        categorias.stream()
                .filter(c -> c.getNombre().equals(h.getCategoria().getNombre()))
                .findFirst()
                .ifPresent(c -> c.calcularEstadisticas(h));
    }

    public void estadisticasColecciones(Hecho h) throws JsonProcessingException {
        if(!(h.getColecciones() == null)){
            for(String handle : h.getColecciones()){
                if(colecciones.stream().noneMatch(c -> c.getHandle().equals(handle))){
                    colecciones.add(new Coleccion(handle));
                }

                colecciones.stream()
                        .filter(c -> c.getHandle().equals(handle))
                        .findFirst()
                        .ifPresent(c -> c.calcularEstadistica(h));
            }
        }

    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public GeneradorEstadisticas() {
        importador = new Importador();
        conexionDB = new ConexionBD();
        categorias = new ArrayList<>();
        colecciones = new ArrayList<>();
    }

    public GeneradorEstadisticas(Importador importador, ConexionBD conexionDB, ArrayList<Categoria> categorias, ArrayList<Coleccion> colecciones) {
        this.importador = importador;
        this.conexionDB = conexionDB;
        this.categorias = categorias;
        this.colecciones = colecciones;
    }

    public Importador getImportador() {
        return importador;
    }

    public void setImportador(Importador importador) {
        this.importador = importador;
    }

    public ConexionBD getConexionDB() {
        return conexionDB;
    }

    public void setConexionDB(ConexionBD conexionDB) {
        this.conexionDB = conexionDB;
    }

    public ArrayList<Categoria> getCategorias() {
        return categorias;
    }

    public void setCategorias(ArrayList<Categoria> categorias) {
        this.categorias = categorias;
    }

    public void addCategoria(Categoria categoria){
        categorias.add(categoria);
    }

    public ArrayList<Coleccion> getColecciones() {
        return colecciones;
    }

    public void setColecciones(ArrayList<Coleccion> colecciones) {
        this.colecciones = colecciones;
    }

    public void addColeccion(Coleccion coleccion){
        colecciones.add(coleccion);
    }
}
