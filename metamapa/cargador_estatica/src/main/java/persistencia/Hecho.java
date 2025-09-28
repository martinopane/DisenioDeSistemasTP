package persistencia;

import java.time.LocalDate;
import java.util.Date;

public class Hecho {
    private String titulo;
    private String descripcion;
    private String categoria;
    private int latitud;
    private int longitud;
    private LocalDate fechaCarga;
    private LocalDate fechaHecho;

    public Hecho() {

    }

    public Hecho(String nombre, String descripcion, String categoria, int latitud, int longitud, LocalDate fechaCarga, LocalDate fechaHecho) {
        this.titulo = nombre;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.latitud = latitud;
        this.longitud = longitud;
        this.fechaCarga = fechaCarga;
        this.fechaHecho = fechaHecho;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String nombre) {
        this.titulo = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getLatitud() {
        return latitud;
    }

    public void setLatitud(int latitud) {
        this.latitud = latitud;
    }

    public int getLongitud() {
        return longitud;
    }

    public void setLongitud(int longitud) {
        this.longitud = longitud;
    }

    public LocalDate getFechaCarga() {
        return fechaCarga;
    }

    public void setFechaCarga(LocalDate fechaCarga) {
        this.fechaCarga = fechaCarga;
    }

    public LocalDate getFechaHecho() {
        return fechaHecho;
    }

    public void setFechaHecho(LocalDate fechaHecho) {
        this.fechaHecho = fechaHecho;
    }
}
