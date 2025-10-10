package modelo.Colecciones;

import modelo.Agregador.Agregador;
import modelo.Criterios.CriterioDePertenencia;
import modelo.Criterios.Filtrador;
import modelo.Consenso.Consenso;
import modelo.Colecciones.Fuentes.Fuente;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;


public class Coleccion {

    private String identificador;
    private String titulo;
    private String descripcion;
    private String handler;
    private Cuenta creador;
    private ArrayList<Hecho> hechos;
    private ArrayList<CriterioDePertenencia> criteriosDePertenencia;
    private Filtrador filtrador;
    private Consenso consenso;

    public Coleccion(String identificador, String titulo, String descripcion, Cuenta creador, ArrayList<Hecho> hechos, ArrayList<CriterioDePertenencia> criteriosDePertenencia) {
        this.identificador = identificador;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.creador = creador;
        this.hechos = hechos;
        this.criteriosDePertenencia = criteriosDePertenencia;
        this.handler = UUID.randomUUID().toString();
    }

    public List<Hecho> obtenerHechos() {
        ArrayList<Hecho> listaHechos;

        listaHechos = Agregador.getInstancia().getHechos();

        ArrayList<Hecho> hechosColeccion = filtrador.filtrarHechos(listaHechos, criteriosDePertenencia);

        hechos = hechosColeccion;
        return hechosColeccion;
    }

    public List<Hecho> filtrarHechos(ArrayList<CriterioDePertenencia> criterios) {
        return filtrador.filtrarHechos(this.hechos, criterios);
    }

    /*
    public void quitarFuente(Fuente fuente) {
        hechos.removeIf(hecho -> hecho.getFuente().equals(fuente));
    }

    public void agregarFuente(Fuente fuente) {
        ArrayList<Hecho> hechosNuevos = fuente.importarHechos(null);
        hechos.addAll(hechosNuevos);
    }*/

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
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

    public Cuenta getCreador() {
        return creador;
    }

    public void setCreador(Cuenta creador) {
        this.creador = creador;
    }

    public List<Hecho> getHechos() {
        return hechos;
    }

    public void setHechos(ArrayList<Hecho> hechos) {
        this.hechos = hechos;
    }

    public List<CriterioDePertenencia> getCriteriosDePertenencia() {
        return criteriosDePertenencia;
    }

    public void setCriteriosDePertenencia(ArrayList<CriterioDePertenencia> criteriosDePertenencia) {
        this.criteriosDePertenencia = criteriosDePertenencia;
    }

    public String getHandler() {
        return handler;
    }

    public void setHandler(String handler) {
        this.handler = handler;
    }

    public static boolean esValida(Coleccion coleccion, List<String> errores) {

        if (coleccion == null) {
            errores.add("La colección no puede ser nula.");
            return false;
        }

        return true;
    }

    @Override
    public String toString() {
        return "Coleccion{" +
                "identificador='" + identificador + '\'' +
                ", titulo=" + titulo +
                '}';}

}

