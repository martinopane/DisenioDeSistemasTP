package Modelo;

import Persistencia.BDUtils;
import Persistencia.Repositorios.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TimerTask;
import java.util.stream.Collectors;

public class GeneradorEstadisticas extends TimerTask {
    private Importador importador;
    private ConexionBD conexionDB;
    private List<Categoria> categorias;
    private List<Coleccion> colecciones;

    private final RepositorioCategorias repoCategorias = RepositorioCategorias.get();
    private final RepositorioColecciones repoColecciones = RepositorioColecciones.get();
    private final RepositorioProvincias repoProvincias = RepositorioProvincias.get();

    @Override
    public void run() {
        try {
            List<Hecho> hechos = importador.realizarImportacion();
            System.out.println(hechos.size());
            generarEstadisticas(hechos);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public void generarEstadisticas(List<Hecho> hechos) {
        EntityManager em = BDUtils.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            // Cargar listas iniciales (managed)
            List<Coleccion> colecciones = repoColecciones.listAll(em);
            List<Categoria> categorias = repoCategorias.listAll(em);

            if(!categorias.isEmpty()){
                categorias.forEach(c -> c.setHechosTotales(0));
            }

            // Mapas cache locales: evitar queries repetidos
            Map<String,Categoria> categoriasMap = categorias.stream()
                    .collect(Collectors.toMap(Categoria::getNombre, c -> c));
            Map<String,Coleccion> coleccionesMap = colecciones.stream()
                    .collect(Collectors.toMap(Coleccion::getHandle, c -> c));

            GeneracionEstadisticas generacion = new GeneracionEstadisticas();
            generacion.setFechaGeneracion(LocalDate.now());
            em.persist(generacion); // persistimos la cabecera ahora para poder setear FK en estadísticas

            EstadisticaSolicitudes estadisticaSolicitudes = new EstadisticaSolicitudes();
            // NOTE: no persistir las estadísticas de minuto/hora/provincia ahora; se harán al final
            // Asegurarse que estadisticaSolicitudes sea manejada:
            em.persist(estadisticaSolicitudes);
            estadisticaSolicitudes.setReporte(generacion);
            generacion.getEstadisticas().add(estadisticaSolicitudes);

            // Procesar hechos: mutar entidades managed en memoria
            for (Hecho h : hechos) {
                // Categoria

                String nombreCat = h.getCategoria().getNombre();
                Categoria catManaged = categoriasMap.get(nombreCat);
                if (catManaged == null) {
                    // crear y persistir nueva categoria
                    Categoria nueva = h.getCategoria();
                    repoCategorias.insert(em, nueva); // em.persist
                    categoriasMap.put(nueva.getNombre(), nueva);
                    catManaged = nueva;
                }
                // calcular estadísticas en memoria (usa listas en la entidad)
                catManaged.calcularEstadisticas(h);

                // Colecciones
                if (h.getColecciones() != null) {
                    for (Coleccion c : h.getColecciones()) {
                        Coleccion colManaged = coleccionesMap.get(c.getHandle());
                        if (colManaged == null) {
                            Coleccion nuevaCol = c;
                            repoColecciones.insert(em, nuevaCol);
                            coleccionesMap.put(nuevaCol.getHandle(), nuevaCol);
                            colManaged = nuevaCol;
                        }
                        colManaged.calcularEstadistica(h);
                    }
                }

                // Estadistica Solicitudes (aux)
                estadisticaSolicitudes.calcularEstadistica(h);
            }

            // Recolectar y persistir todas las estadisticas creadas en memoria
            // Categorias
            for (Categoria c : categoriasMap.values()) {
                List<Estadistica> estadisticas = c.getEstadisticas();
                for (Estadistica e : estadisticas) {
                    e.setReporte(generacion);
                    e.persistirse(em);
                }
                // actualizar la categoria managed si es necesario
                em.merge(c);
            }

            // Colecciones
            for (Coleccion co : coleccionesMap.values()) {
                List<Estadistica> estadisticas = co.getEstadisticas();
                for (Estadistica e : estadisticas) {
                    e.setReporte(generacion);
                    e.persistirse(em);
                }
                em.merge(co);
            }

            tx.commit();
        } catch (RuntimeException ex) {
            if (tx != null && tx.isActive()) tx.rollback();
            throw ex;
        } finally {
            if (em.isOpen()) em.close();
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
