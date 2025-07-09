package clases.Colecciones;

import clases.Criterios.CriterioDePertenencia;
import clases.Fuentes.Fuente;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Coleccion {
    private String identificador;
    private String titulo;
    private String descripcion;
    private String handler;
    private Cuenta creador;
    private Fuente fuente;
    private ArrayList<Hecho> hechos;
    private ArrayList<CriterioDePertenencia> criteriosDePertenencia;
    private Filtrador filtrador;
    private Consenso consenso;

    public Coleccion(String identificador, String titulo, String descripcion, Cuenta creador, Fuente fuente, ArrayList<Hecho> hechos, ArrayList<CriterioDePertenencia> criteriosDePertenencia) {
        this.identificador = identificador;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.creador = creador;
        this.fuente = fuente;
        this.hechos = hechos;
        this.criteriosDePertenencia = criteriosDePertenencia;
        this.handler = UUID.randomUUID().toString();
    }

    public List<Hecho> obtenerHechos() {
        ArrayList<Hecho> listaHechos = new ArrayList<>();

        listaHechos = fuente.importarHechos("...");

        ArrayList<Hecho> hechosColeccion = new ArrayList<>();

        for(Hecho h : listaHechos) {
            for(CriterioDePertenencia c : criteriosDePertenencia) {
                if(c.cumpleCriterio(h)){
                    hechosColeccion.add(h);
                    break;
                }
            }
        }
        return hechosColeccion;
    }

    public List<Hecho> filtrarHechos(List<CriterioDePertenencia> criterios) {
        ArrayList<Hecho> hechosColeccion = this.hechos;

        ArrayList<Hecho> hechosFiltrados = new ArrayList<>();

        for(Hecho h : hechosColeccion) {
            for(CriterioDePertenencia c : criterios) {
                if(c.cumpleCriterio(h)){
                    hechosFiltrados.add(h);
                    break;
                }
            }
        }
        return hechosFiltrados;
    }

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

    public Fuente getFuente() {
        return fuente;
    }

    public void setFuente(Fuente fuente) {
        this.fuente = fuente;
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
}
