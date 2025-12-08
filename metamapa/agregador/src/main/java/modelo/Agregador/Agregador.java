package modelo.Agregador;

import modelo.Colecciones.Hecho;
import modelo.Criterios.Filtrador;
import modelo.Normalizacion.*;
import persistencia.RepositorioCategorias;
import persistencia.RepositorioEtiquetas;
import persistencia.RepositorioHechos;
import persistencia.RepositorioUbicaciones;

import java.util.ArrayList;
import java.util.List;
import java.util.TimerTask;

public class Agregador extends TimerTask {
    private Filtrador filtrador;
    private static Agregador instancia;

    private RepositorioHechos repoHechos;
    private List<Normalizador> normalizadores = new ArrayList<>();

    private Agregador() {
        this.filtrador = Filtrador.getInstancia();

        this.repoHechos = RepositorioHechos.getInstancia();

        RepositorioCategorias repoCategorias = RepositorioCategorias.getInstancia();
        RepositorioUbicaciones repoUbicaciones = RepositorioUbicaciones.getInstancia();
        RepositorioEtiquetas repoEtiquetas = new RepositorioEtiquetas(); // CORREGIDO: Sin pasarle EntityManager

        // Inicializamos normalizadores
        this.agregarNormalizador(new NormalizarCategoria(repoCategorias));
        this.agregarNormalizador(new NormalizarUbicacion(repoUbicaciones));
        this.agregarNormalizador(new NormalizarFecha());
        this.agregarNormalizador(new NormalizarEtiqueta(repoEtiquetas));
    }

    public static synchronized Agregador getInstancia() {
        if (instancia == null) {
            instancia = new Agregador();
        }
        return instancia;
    }

    public Filtrador getFiltrador() {
        return filtrador;
    }

    public void setFiltrador(Filtrador filtrador) {
        this.filtrador = filtrador;
    }

    public List<Hecho> getHechos() {
        return repoHechos.findAll();
    }

    @Override
    public void run(){
        TareasDeCarga.ejecutarCargas();
    }

    public void agregarNormalizador(Normalizador normalizador) {
        this.normalizadores.add(normalizador);
    }

    public void agregarHecho(Hecho hechoExterno) {
        // 1. Verificar duplicados
        if (repoHechos.existeHechoConTitulo(hechoExterno.getTitulo())) {
            System.out.println("Hecho duplicado, omitiendo: " + hechoExterno.getTitulo());
            return;
        }

        // Asignar relación bidireccional si hace falta
        if (hechoExterno.getContenidosMultimedia() != null) {
            for (modelo.Colecciones.ContenidoMultimedia media : hechoExterno.getContenidosMultimedia()) {
                media.setHecho(hechoExterno);
            }
        }

        // 2. Normalizar
        for (Normalizador normalizador : normalizadores) {
            try {
                normalizador.normalizar(hechoExterno);
            } catch (Exception e) {
                System.err.println("Error normalizando hecho '" + hechoExterno.getTitulo() + "': " + e.getMessage());
            }
        }

        // 3. Guardar
        repoHechos.save(hechoExterno);
        System.out.println("Hecho agregado y normalizado: " + hechoExterno.getTitulo());
    }
}