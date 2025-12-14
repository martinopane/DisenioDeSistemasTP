package modelo.Agregador;

import jakarta.persistence.NoResultException;
import modelo.Colecciones.*;
import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Fuentes.TipoFuente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;


import modelo.Colecciones.Hecho;
import persistencia.*;

import java.util.ArrayList;
import java.util.List; // Importar List
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors; // Importar Collectors

public class TareasDeCarga {

    private static final int BATCH_SIZE = 1;


    public static void ejecutarCargas() {
        System.out.println("Iniciando tarea de carga desde TODAS las fuentes...");


        ConexionCargadores conexion = new ConexionCargadores();

        List<ConexionCargadores.HechoDTO> hechosDinamicosDTO = conexion.obtenerHechosDinamica();
        System.out.println("Se obtuvieron " + hechosDinamicosDTO.size() + " hechos dinámicos.");

       List<ConexionCargadores.HechoDTO> hechosEstaticosDTO = conexion.obtenerHechosEstatica();
       System.out.println("Se obtuvieron " + hechosEstaticosDTO.size() + " hechos estáticos.");

        List<ConexionCargadores.HechoDTO> todosHechosDTO = new ArrayList<>(hechosDinamicosDTO);

         todosHechosDTO.addAll(hechosEstaticosDTO);


        if (todosHechosDTO.isEmpty()) {
            System.out.println("No se encontraron nuevos hechos en ninguna fuente. Tarea finalizada.");
            return;
        }
        System.out.println("Total hechos a procesar: " + todosHechosDTO.size() + ". Optimizando la validación...");

        RepositorioHechos repoHechos = RepositorioHechos.getInstancia();
        Set<String> titulosExistentes = repoHechos.findAllTitulos();
        System.out.println("Caché de Títulos cargada: " + titulosExistentes.size() + " existentes.");

        RepositorioCategorias repoCategorias = RepositorioCategorias.getInstancia();
        Map<String, Categoria> mapaCategorias = repoCategorias.findAllAsMap();
        System.out.println("Caché de Categorías cargada: " + mapaCategorias.size() + " existentes.");

        RepositorioUbicaciones repoUbicaciones = RepositorioUbicaciones.getInstancia();
        Map<String, Ubicacion> mapaUbicaciones = repoUbicaciones.findAllAsMap();
        System.out.println("Caché de Ubicaciones cargada: " + mapaUbicaciones.size() + " existentes.");


        /*RepositorioFuentes repoFuentes = RepositorioFuentes.get();
        Map<TipoFuente, Fuente> mapaFuentes = repoFuentes.findAllAsMap();
        System.out.println("Caché de Fuentes cargada: " + mapaFuentes.size() + " existentes.");*/

        ExternalUbicacion servicioUbicacion = ExternalUbicacion.getInstancia();
        int apiCalls = 0;
        int hechosNuevos = 0;

        EntityManager em = null;
        EntityTransaction tx = null;

        try {
            em = JPAUtil.getEntityManager();
            tx = em.getTransaction();
            tx.begin();

            for (ConexionCargadores.HechoDTO dto : todosHechosDTO) {

                // 3.1. Validar si el hecho ya existe por título
                if (dto.getTitulo() == null || dto.getTitulo().trim().isEmpty() || titulosExistentes.contains(dto.getTitulo())) {
                    continue; // Saltar duplicado o inválido
                }

                // 3.2. Normalizar Origen
                Origen origenEnum;
                try {
                    origenEnum = Origen.valueOf(dto.getOrigen().toUpperCase());
                } catch (IllegalArgumentException | NullPointerException e) {
                    System.err.println("Origen inválido: " + dto.getOrigen() + ". Usando CONTRIBUYENTE.");

                    origenEnum = Origen.CONTRIBUYENTE;
                }


                TipoFuente tipoFuenteDto;
                if (origenEnum == Origen.DATASET) {
                    tipoFuenteDto = TipoFuente.ESTATICA;
                } else if (origenEnum == Origen.CONTRIBUYENTE) {
                    tipoFuenteDto = TipoFuente.DINAMICA;
                } else {

                    System.err.println("No se pudo determinar TipoFuente para Origen: " + origenEnum + ". Omitiendo hecho.");
                    continue;
                }
                Fuente fuenteNormalizada = null;
                if (dto.getUrlFuente() != null) {
                    fuenteNormalizada = asegurarFuente(em, dto.getUrlFuente(), tipoFuenteDto);
                }

                String nombreCategoria = dto.getCategoriaNombre();
                if (nombreCategoria == null) nombreCategoria = "Desconocida";

                Categoria categoriaNormalizada = mapaCategorias.get(nombreCategoria);
                if (categoriaNormalizada == null) {
                    categoriaNormalizada = new Categoria(nombreCategoria);
                    em.persist(categoriaNormalizada);
                    mapaCategorias.put(nombreCategoria, categoriaNormalizada);
                }


                Double lat = dto.getLatitud();
                Double lon = dto.getLongitud();

                if (lat == null || lon == null) {
                    System.err.println("Hecho omitido (coordenadas nulas): " + dto.getTitulo());
                    continue;
                }


                String coordsKey = lat + "," + lon;
                Ubicacion ubicacionNormalizada = mapaUbicaciones.get(coordsKey);

                if (ubicacionNormalizada == null) {

                    ubicacionNormalizada = new Ubicacion(lat, lon);


                    try {
                        System.out.println("Llamando a API de ubicación para: " + lat + "," + lon);
                        Ubicacion ubiEnriquecida = servicioUbicacion.obtenerUbicacionNormalizada(lat, lon);
                        ubicacionNormalizada.setPais(ubiEnriquecida.getPais());
                        ubicacionNormalizada.setProvincia(ubiEnriquecida.getProvincia());
                        ubicacionNormalizada.setLocalidad(ubiEnriquecida.getLocalidad());
                        apiCalls++;

                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException ie) {
                            System.err.println("La pausa de Rate-Limit fue interrumpida. Continuando...");
                            Thread.currentThread().interrupt();
                        }


                    } catch (Exception e) {
                        System.err.println("Fallo API ubicación: " + e.getMessage());
                        ubicacionNormalizada.setPais("Desconocido");
                        ubicacionNormalizada.setProvincia("Desconocido");
                        ubicacionNormalizada.setLocalidad("Desconocida");
                    }

                    em.persist(ubicacionNormalizada);
                    mapaUbicaciones.put(coordsKey, ubicacionNormalizada);
                }


                Hecho hecho = new Hecho(
                        dto.getTitulo(),
                        dto.getDescripcion(),
                        dto.getFechaHecho(),
                        ubicacionNormalizada,
                        categoriaNormalizada,
                        origenEnum
                );

                hecho.setVisible(true);
                hecho.setEstado(EstadoHecho.ACEPTADA);
                hecho.setFuente(fuenteNormalizada);
                if (dto.getContenidosMultimedia() != null) {

                    for (ConexionCargadores.ContenidoMultimediaDTO mediaDTO : dto.getContenidosMultimedia()) {


                        modelo.Colecciones.ContenidoMultimedia media = new modelo.Colecciones.ContenidoMultimedia();
                        media.setNombre(mediaDTO.getNombre());
                        media.setTipoMime(mediaDTO.getTipoMime());
                        media.setUrl(mediaDTO.getUrl());


                        hecho.agregarMultimedia(media);
                    }
                }


                em.persist(hecho);
                hechosNuevos++;
                titulosExistentes.add(hecho.getTitulo());

                if (hechosNuevos % BATCH_SIZE == 0) {
                    System.out.println("Procesando lote... " + hechosNuevos + " hechos guardados.");
                    tx.commit();
                    tx.begin();

                    em.clear();
                    // Recargar cachés (opcional, pero más seguro si las relaciones se complican)
                    // mapaCategorias = repoCategorias.findAllAsMap();
                    // mapaUbicaciones = repoUbicaciones.findAllAsMap();
                    // mapaFuentes = repoFuentes.findAllAsMap();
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
            if (em != null && em.isOpen()) em.close();
        }

        System.out.println("Tarea de carga finalizada. Hechos nuevos guardados: " + hechosNuevos + " de " + todosHechosDTO.size() + " recibidos.");
        System.out.println("Se realizaron " + apiCalls + " llamadas a la API de ubicación.");
    }

    private static Fuente asegurarFuente(EntityManager em, String nombreFile, TipoFuente tipo) {
        Fuente fuente;
        try {
            fuente = em.createQuery("FROM Fuente f where f.url = :n and f.tipoFuente = :t", Fuente.class)
                    .setParameter("n", nombreFile)
                    .setParameter("t", tipo)
                    .getSingleResult();
        }
        catch (NoResultException e) {
            fuente = null;
        }
        if(fuente == null) {
            Fuente f = new Fuente();
            f.setUrl(nombreFile);
            f.setTipo(tipo);
            f.setReprocesar(false);
            em.persist(f);
            return f;
        } else{
            return fuente;
        }
    }
}