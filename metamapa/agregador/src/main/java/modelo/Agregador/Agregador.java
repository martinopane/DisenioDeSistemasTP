package modelo.Agregador;

// imports añadidos xD
import jakarta.persistence.EntityManager;
import modelo.Normalizacion.Normalizador;
import modelo.Normalizacion.NormalizarCategoria;
import modelo.Normalizacion.NormalizarFecha;
import modelo.Normalizacion.NormalizarUbicacion;
import persistencia.JPAUtil;
import persistencia.RepositorioCategorias;
import persistencia.RepositorioHechos;
import persistencia.RepositorioUbicaciones;
import java.util.List;

// fin de imports añadidos :)

import modelo.Criterios.Filtrador;
import modelo.Colecciones.Hecho;
import java.util.ArrayList;
import java.util.TimerTask;

public class Agregador extends TimerTask {
    //private ArrayList<Hecho> hechos; (esto supuestamente lo eliminamos porque hay que usar la bbdd)
    private Filtrador filtrador;
    private static Agregador instancia;
    private ConexionCargadores conexionCargadores;

    // Nuevos atributos para persistencia y normalización
    private RepositorioHechos repoHechos;
    private RepositorioCategorias repoCategorias;
    private List<Normalizador> normalizadores = new ArrayList<>();

    //private Agregador(){
    //   hechos = new ArrayList<Hecho>();
    // filtrador = Filtrador.getInstancia();
    // }


    // este constructor fue modificado para recibir los repos que necesita
    private Agregador(RepositorioHechos repoHechos, RepositorioCategorias repoCategorias) {
        // this.hechos = new ArrayList<Hecho>(); // <-- Se elimina
        this.filtrador = Filtrador.getInstancia(); // <-- Se mantiene
        this.repoHechos = repoHechos;
        this.repoCategorias = repoCategorias;
        // this.conexionCargadores = ... // Si es necesario inicializarlo, se hace aquí
    }

//este lo cambiamos por el que sigue
//    public static Agregador getInstancia(){
//        if(instancia == null){
//            instancia = new Agregador();
//        }
//
//        return instancia;
//    }

    public static Agregador getInstancia() {
        if (instancia == null) {

            // 1. Obtenemos el EntityManager de JPAUtil
            EntityManager em = JPAUtil.getEntityManager();

            // 2. Creamos los Repositorios
            RepositorioHechos repoHechos = new RepositorioHechos();
            RepositorioCategorias repoCategorias = new RepositorioCategorias(em);
            RepositorioUbicaciones repoUbicaciones = new RepositorioUbicaciones(em);

            // 3. Creamos la instancia del Agregador pasándole los repos
            instancia = new Agregador(repoHechos, repoCategorias);

            // 4. Le añadimos los normalizadores que usará
            instancia.agregarNormalizador(new NormalizarCategoria(repoCategorias));
            instancia.agregarNormalizador(new NormalizarUbicacion(repoUbicaciones));
            instancia.agregarNormalizador(new NormalizarFecha());
        }

        return instancia;
    }


    public Filtrador getFiltrador() {
        return filtrador;
    }

    public void setFiltrador(Filtrador filtrador) {
        this.filtrador = filtrador;
    }

//    public ArrayList<Hecho> getHechos() {
//        return hechos;
//    }

    public List<Hecho> getHechos() {
        return repoHechos.findAll();
    }

//    public void setHechos(ArrayList<Hecho> hechos) {
//        this.hechos = hechos;
//    }

    @Override
    public void run() {
        TareasDeCarga.ejecutarCargaEstatica();
    }


    public void agregarNormalizador(Normalizador normalizador) {
        this.normalizadores.add(normalizador);
    }

    /**
     * Este es el nuevo método principal para procesar un hecho.
     * TareasDeCarga debería llamar a este método por cada hecho que encuentra.
     */
    public void agregarHecho(Hecho hechoExterno) {
        // 1. Verificar duplicados usando el repositorio
        if (repoHechos.existeHechoConTitulo(hechoExterno.getTitulo())) {
            System.out.println("Hecho duplicado, omitiendo: " + hechoExterno.getTitulo());
            return;
        }

        // 2. Ejecutar todos los normalizadores (Categoría, Ubicación, Fecha)
        for (Normalizador normalizador : normalizadores) {
            normalizador.normalizar(hechoExterno);
        }

        // 3. Guardar el hecho normalizado en la BBDD
        repoHechos.save(hechoExterno);
        System.out.println("Hecho agregado y normalizado: " + hechoExterno.getTitulo());
    }
}
// --- FIN MÉTODOS NUEVOS ---

