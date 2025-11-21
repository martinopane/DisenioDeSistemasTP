package Modelo;

import Persistencia.BDUtils;
import Persistencia.Repositorios.RepositorioCategorias;
import Persistencia.Repositorios.RepositorioColecciones;
import Persistencia.Repositorios.RepositorioGeneracion;
import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.TimerTask;

public class GeneradorEstadisticas extends TimerTask {
    private Importador importador;
    private ConexionBD conexionDB;
    private List<Categoria> categorias;
    private List<Coleccion> colecciones;

    @Override
    public void run() {
        try {
            List<Hecho> hechos = importador.importarHechos();
            generarEstadisticas(hechos);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public void generarEstadisticas(List<Hecho> hechos) throws JsonProcessingException {
        colecciones = RepositorioColecciones.get().listAll();
        categorias = RepositorioCategorias.get().listAll();
        GeneracionEstadisticas generacionEstadisticas = new GeneracionEstadisticas();
        generacionEstadisticas.setFechaGeneracion(LocalDate.now());

        EstadisticaSolicitudes estadisticaSolicitudes = new EstadisticaSolicitudes();

        for (Hecho h : hechos) {
            estadisticasCategorias(h);
            estadisticasColecciones(h);
            estadisticaSolicitudes.calcularEstadistica(h);
        }

        generacionEstadisticas.getEstadisticas().add(estadisticaSolicitudes);

        for(Categoria c : categorias) {
            RepositorioCategorias.get().update(c);
            generacionEstadisticas.getEstadisticas().addAll(c.getEstadisticas());
        }

        for(Coleccion c : colecciones) {
            generacionEstadisticas.getEstadisticas().addAll(c.getEstadisticas());
        }

        RepositorioGeneracion.get().insert(generacionEstadisticas);

        for(Estadistica e : generacionEstadisticas.getEstadisticas()){
            e.setReporte(generacionEstadisticas);
            e.persistirse();
        }
    }

    public void estadisticasCategorias(Hecho h) throws JsonProcessingException {
        if(categorias.stream().noneMatch(c -> c.getNombre().equals(h.getCategoria().getNombre()))) {
            RepositorioCategorias.get().insert(h.getCategoria());
            categorias.add(h.getCategoria());
        }

        categorias.stream()
                .filter(c -> c.getNombre().equals(h.getCategoria().getNombre()))
                .findFirst()
                .ifPresent(c -> c.calcularEstadisticas(h));
    }

    public void estadisticasColecciones(Hecho h) throws JsonProcessingException {
        if(!(h.getColecciones() == null)){
            for(Coleccion coleccion : h.getColecciones()){
                if(colecciones.stream().noneMatch(c -> c.getHandle().equals(coleccion.getHandle()))){
                    RepositorioColecciones.get().insert(coleccion);
                    colecciones.add(coleccion);
                }

                colecciones.stream()
                        .filter(c -> c.getHandle().equals(coleccion.getHandle()))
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

    public List<Categoria> getCategorias() {
        return categorias;
    }

    public void setCategorias(ArrayList<Categoria> categorias) {
        this.categorias = categorias;
    }

    public void addCategoria(Categoria categoria){
        categorias.add(categoria);
    }

    public List<Coleccion> getColecciones() {
        return colecciones;
    }

    public void setColecciones(ArrayList<Coleccion> colecciones) {
        this.colecciones = colecciones;
    }

    public void addColeccion(Coleccion coleccion){
        colecciones.add(coleccion);
    }
}
