package Modelo;

import java.time.LocalDate;
import java.util.List;

public class Hecho {
    private String titulo;
    private String descripcion;
    private String categoria;
    private double latitud;
    private double longitud;
    private LocalDate fechaHecho;
    private LocalDate fechaCarga;
    private List<ContenidoMultimedia> multimedias;
    private Persona contribuyente;
    private boolean anonimo;

    public Hecho() {
    }


    public Hecho(String titulo, String descripcion, String categoria, int longitud, int latitud, LocalDate fechaHecho, LocalDate fechaCarga, List<ContenidoMultimedia> multimedias, Persona contribuyente, boolean anonimo) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.longitud = longitud;
        this.latitud = latitud;
        this.fechaHecho = fechaHecho;
        this.fechaCarga = fechaCarga;
        this.multimedias = multimedias;
        this.contribuyente = contribuyente;
        this.anonimo = anonimo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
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

    public double  getLongitud() {
        return longitud;
    }

    public void setLongitud(Double longitud) {
        this.longitud = longitud;
    }

    public double  getLatitud() {
        return latitud;
    }

    public void setLatitud(Double latitud) {
        this.latitud = latitud;
    }

    public LocalDate getFechaHecho() {
        return fechaHecho;
    }

    public void setFechaHecho(LocalDate fechaHecho) {
        this.fechaHecho = fechaHecho;
    }

    public LocalDate getFechaCarga() {
        return fechaCarga;
    }

    public void setFechaCarga(LocalDate fechaCarga) {
        this.fechaCarga = fechaCarga;
    }

    public List<ContenidoMultimedia> getMultimedias() {
        return multimedias;
    }

    public void setMultimedias(List<ContenidoMultimedia> multimedias) {
        this.multimedias = multimedias;
    }

    public Persona getContribuyente() {
        return contribuyente;
    }

    public void setContribuyente(Persona contribuyente) {
        this.contribuyente = contribuyente;
    }

    public boolean isAnonimo() {
        return anonimo;
    }

    public void setAnonimo(boolean anonimo) {
        this.anonimo = anonimo;
    }
}