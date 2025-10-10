package modelo;

import java.time.LocalDate;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Hecho {

    @Id
    @GeneratedValue

    private String titulo;
    private String descripcion;
    private String categoria;
    private int longitud;
    private int latitud;
    private LocalDate fechaHecho;
    private LocalDate fechaCarga;
    private List<String> multimedia;
    private Persona contribuyente;
    private boolean anonimo;

    public Hecho(String titulo,
                 String descripcion,
                 String categoria,
                 int longitud,
                 int latitud,
                 LocalDate fechaHecho,
                 LocalDate fechaCarga,
                 List<String> multimedia,
                 Persona contribuyente,
                 boolean anonimo) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.longitud = longitud;
        this.latitud = latitud;
        this.fechaHecho = fechaHecho;
        this.fechaCarga = fechaCarga;
        this.multimedia = multimedia;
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

    public int getLongitud() {
        return longitud;
    }

    public void setLongitud(int longitud) {
        this.longitud = longitud;
    }

    public int getLatitud() {
        return latitud;
    }

    public void setLatitud(int latitud) {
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

    public List<String> getMultimedia() {
        return multimedia;
    }

    public void setMultimedia(List<String> multimedia) {
        this.multimedia = multimedia;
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