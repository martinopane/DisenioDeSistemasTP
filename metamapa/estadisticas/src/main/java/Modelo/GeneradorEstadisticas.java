package Modelo;

import java.util.HashSet;

public class GeneradorEstadisticas {
    private Importador importador;
    private ConexionBD conexionDB;
    private HashSet<Categoria> categorias;
    private HashSet<Coleccion> colecciones;

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public GeneradorEstadisticas() {
        importador = new Importador();
        conexionDB = new ConexionBD();
        categorias = new HashSet<>();
        colecciones = new HashSet<>();
    }

    public GeneradorEstadisticas(Importador importador, ConexionBD conexionDB, HashSet<Categoria> categorias, HashSet<Coleccion> colecciones) {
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

    public HashSet<Categoria> getCategorias() {
        return categorias;
    }

    public void setCategorias(HashSet<Categoria> categorias) {
        this.categorias = categorias;
    }

    public void addCategoria(Categoria categoria){
        categorias.add(categoria);
    }

    public HashSet<Coleccion> getColecciones() {
        return colecciones;
    }

    public void setColecciones(HashSet<Coleccion> colecciones) {
        this.colecciones = colecciones;
    }

    public void addColeccion(Coleccion coleccion){
        colecciones.add(coleccion);
    }
}
