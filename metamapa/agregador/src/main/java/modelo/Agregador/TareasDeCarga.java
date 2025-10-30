package modelo.Agregador;

import modelo.Colecciones.*;
import persistencia.JPAUtil;
import persistencia.RepositorioCategorias;
import persistencia.RepositorioHechos;
import persistencia.RepositorioUbicaciones;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

public class TareasDeCarga {

    private static final int BATCH_SIZE = 100;

    public static void ejecutarCargaEstatica() {
        System.out.println("Iniciando tarea de carga desde el servicio estático...");

        // 1. OBTENER DATOS CRUDOS (DTOs)
        ConexionCargadores conexion = new ConexionCargadores();
        ArrayList<ConexionCargadores.HechoDTO> hechosDTO = conexion.obtenerHechosEstatica();
        System.out.println("Se obtuvieron " + hechosDTO.size() + " hechos. Optimizando la validación...");

        // 2. OPTIMIZACIÓN: Cargar cachés de validación
        RepositorioHechos repoHechos = RepositorioHechos.getInstancia();
        Set<String> titulosExistentes = repoHechos.findAllTitulos();
        System.out.println("Se encontraron " + titulosExistentes.size() + " títulos existentes (Caché de Hechos).");

        RepositorioCategorias repoCategorias = RepositorioCategorias.getInstancia();
        Map<String, Categoria> mapaCategorias = repoCategorias.findAllAsMap();
        System.out.println("Se encontraron " + mapaCategorias.size() + " categorías existentes (Caché de Categorías).");

        RepositorioUbicaciones repoUbicaciones = RepositorioUbicaciones.getInstancia();
        Map<String, Ubicacion> mapaUbicaciones = repoUbicaciones.findAllAsMap();
        System.out.println("Se encontraron " + mapaUbicaciones.size() + " ubicaciones existentes (Caché de Ubicaciones).");

        ExternalUbicacion servicioUbicacion = ExternalUbicacion.getInstancia();

        // 3. PROCESAMIENTO Y BATCH
        int hechosNuevos = 0;
        int apiCalls = 0;
        EntityManager em = null;
        EntityTransaction tx = null;

        try {
            em = JPAUtil.getEntityManagerFactory().createEntityManager();
            tx = em.getTransaction();
            tx.begin();

            for (int i = 0; i < hechosDTO.size(); i++) {
                ConexionCargadores.HechoDTO dto = hechosDTO.get(i);

                if (dto.getLatitud() == null || dto.getLongitud() == null) {
                    System.err.println("Coordenadas nulas para el hecho: " + dto.getTitulo() + ". Saltando hecho.");
                    continue;
                }

                if (!titulosExistentes.contains(dto.getTitulo())) {

                    // 3.2. Normalizar Categoría
                    Categoria categoriaNormalizada = mapaCategorias.get(dto.getCategoria());
                    if (categoriaNormalizada == null) {
                        categoriaNormalizada = new Categoria(dto.getCategoria());
                        mapaCategorias.put(dto.getCategoria(), categoriaNormalizada);
                    }

                    // 3.3. LÓGICA DE UBICACIÓN
                    String coordsKey = dto.getLatitud() + "," + dto.getLongitud();
                    Ubicacion ubicacionNormalizada = mapaUbicaciones.get(coordsKey);

                    if (ubicacionNormalizada == null) {
                         // apiCalls++;
                       // ubicacionNormalizada = servicioUbicacion.obtenerUbicacionNormalizada(dto.getLatitud(), dto.getLongitud());

                       //agrego para hacerlo soin tardiccuion via api
                        System.out.println("Cache miss para Ubicacion. Creando entidad parcial para: " + coordsKey);
                        ubicacionNormalizada = new Ubicacion(dto.getLatitud(), dto.getLongitud());
                        mapaUbicaciones.put(coordsKey, ubicacionNormalizada);
                        /// /////////////////////////
                        if (ubicacionNormalizada != null) {
                            mapaUbicaciones.put(coordsKey, ubicacionNormalizada);
                        } else {
                            System.err.println("¡API de Ubicación falló para " + coordsKey + "! Saltando hecho: " + dto.getTitulo());
                            continue;
                        }
                    }

                    // 3.4. Normalizar Origen
                    Origen origenEnum;
                    try {
                        origenEnum = Origen.valueOf(dto.getOrigen().toUpperCase());
                    } catch (Exception e) {
                        origenEnum = Origen.DATASET;
                    }

                    // 3.5. Crear la entidad Hecho
                    Hecho hecho = new Hecho(
                            dto.getTitulo(),
                            dto.getDescripcion(),
                            dto.getFechaHecho(),
                            ubicacionNormalizada,
                            categoriaNormalizada,
                            origenEnum
                    );

                    // 3.6. Persistir y manejar BATCH
                    em.merge(hecho);
                    hechosNuevos++;
                    titulosExistentes.add(hecho.getTitulo());

                    if (hechosNuevos > 0 && hechosNuevos % BATCH_SIZE == 0) {
                        System.out.println("Procesando lote... " + hechosNuevos + " hechos guardados. (Llamadas API hasta ahora: " + apiCalls + ")");
                        em.flush();
                        em.clear();
                    }
                }


            }


            tx.commit();
            System.out.println("Commit final realizado.");


        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
                System.err.println("¡Error! Realizando rollback.");
            }
            e.printStackTrace();
        } finally {
            if (em != null) em.close();
        }

        System.out.println("Tarea de carga finalizada. Hechos nuevos guardados: " + hechosNuevos + " de " + hechosDTO.size() + " recibidos.");
        System.out.println("Se realizaron un total de " + apiCalls + " llamadas a la API de ubicación (en lugar de " + hechosDTO.size() + ").");
    }
}