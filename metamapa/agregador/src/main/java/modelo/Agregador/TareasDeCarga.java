package modelo.Agregador;

import jakarta.persistence.NoResultException;
import modelo.Colecciones.*;
import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Fuentes.TipoFuente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import modelo.Colecciones.Hecho;
import modelo.Normalizacion.NormalizarCategoria;
import modelo.Normalizacion.NormalizarFecha;
import persistencia.*;

import java.util.*;

public class TareasDeCarga {

    private static final int BATCH_SIZE = 10;


    private static class UbicacionEnriquecidaTemp {
        String pais, provincia, localidad;
        public UbicacionEnriquecidaTemp(String pais, String provincia, String localidad) {
            this.pais = pais; this.provincia = provincia; this.localidad = localidad;
        }
    }

    public static void ejecutarCargas() {
        System.out.println("🚀 [TareasDeCarga] Iniciando proceso de carga incremental...");

        ConexionCargadores conexion = new ConexionCargadores();

        // 1. Obtener datos crudos
        List<ConexionCargadores.HechoDTO> hechosDinamicosDTO = conexion.obtenerHechosDinamica();
        System.out.println("📥 Obtenidos " + hechosDinamicosDTO.size() + " hechos dinámicos.");

        List<ConexionCargadores.HechoDTO> hechosEstaticosDTO = conexion.obtenerHechosEstatica();
        System.out.println("📥 Obtenidos " + hechosEstaticosDTO.size() + " hechos estáticos.");

        List<ConexionCargadores.HechoDTO> hechosProxyDTO = conexion.obtenerHechosProxy();
        System.out.println("📥 Obtenidos " + hechosProxyDTO.size() + " hechos proxy.");

        List<ConexionCargadores.HechoDTO> todosHechosDTO = new ArrayList<>(hechosDinamicosDTO);
        todosHechosDTO.addAll(hechosEstaticosDTO);
        todosHechosDTO.addAll(hechosProxyDTO);

        if (todosHechosDTO.isEmpty()) {
            System.out.println("✅ No hay hechos nuevos. Finalizando.");
            return;
        }


        RepositorioHechos repoHechos = RepositorioHechos.getInstancia();
        Set<String> titulosExistentes = repoHechos.findAllTitulos();

        RepositorioCategorias repoCategorias = RepositorioCategorias.getInstancia();
        Map<String, Categoria> mapaCategorias = repoCategorias.findAllAsMap();

        RepositorioUbicaciones repoUbicaciones = RepositorioUbicaciones.getInstancia();
        Map<String, Ubicacion> mapaUbicaciones = repoUbicaciones.findAllAsMap(); // Clave: "lat,lon"

        ExternalUbicacion servicioUbicacion = ExternalUbicacion.getInstancia();
        Map<String, UbicacionEnriquecidaTemp> cacheApiTemp = new HashMap<>();

        NormalizarCategoria normalizadorCategoria = new NormalizarCategoria(repoCategorias);
        NormalizarFecha normalizadorFecha = new NormalizarFecha();
        System.out.println("🧠 [TareasDeCarga] Normalizador de Categorías (IA/Reglas) activado.");

        System.out.println("🔄 Procesando " + todosHechosDTO.size() + " hechos...");

        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = null;

        int procesados = 0;
        int guardadosTotal = 0;
        int llamadasApi = 0;

        try {
            tx = em.getTransaction();
            tx.begin();

            for (ConexionCargadores.HechoDTO dto : todosHechosDTO) {
                procesados++;


                if (dto.getTitulo() == null || dto.getTitulo().trim().isEmpty()) continue;
                if (titulosExistentes.contains(dto.getTitulo())) continue; // Ya existe

                Double lat = dto.getLatitud();
                Double lon = dto.getLongitud();
                if (lat == null || lon == null) continue;


                String coordsKey = lat + "," + lon;
                Ubicacion ubicacion = mapaUbicaciones.get(coordsKey);

                if (ubicacion == null) {

                    UbicacionEnriquecidaTemp datosEnriquecidos = cacheApiTemp.get(coordsKey);

                    if (datosEnriquecidos == null) {
                        try {
                            System.out.print("🌍 API Call [" + procesados + "/" + todosHechosDTO.size() + "] para " + coordsKey + "... ");

                            Ubicacion ubiApi = servicioUbicacion.obtenerUbicacionNormalizada(lat, lon);

                            datosEnriquecidos = new UbicacionEnriquecidaTemp(ubiApi.getPais(), ubiApi.getProvincia(), ubiApi.getLocalidad());
                            cacheApiTemp.put(coordsKey, datosEnriquecidos);

                            System.out.println("✅ " + ubiApi.getPais() + " - " + ubiApi.getProvincia());
                            llamadasApi++;


                            Thread.sleep(1000);

                        } catch (Exception e) {
                            System.out.println("⚠️ Fallo API (se usará Desconocido): " + e.getMessage());
                            datosEnriquecidos = new UbicacionEnriquecidaTemp("Desconocido", "Desconocido", "Desconocida");
                            cacheApiTemp.put(coordsKey, datosEnriquecidos);
                        }
                    }

                    // Creamos la nueva entidad Ubicacion
                    ubicacion = new Ubicacion(lat, lon);
                    ubicacion.setPais(datosEnriquecidos.pais);
                    ubicacion.setProvincia(datosEnriquecidos.provincia);
                    ubicacion.setLocalidad(datosEnriquecidos.localidad);

                    em.persist(ubicacion);

                    mapaUbicaciones.put(coordsKey, ubicacion);
                }


                String nombreCatCrudo = (dto.getCategoriaNombre() != null) ? dto.getCategoriaNombre() : "Desconocida";


                String nombreCatNormalizado = normalizadorCategoria.normalizar(nombreCatCrudo);

                if (!nombreCatCrudo.equalsIgnoreCase(nombreCatNormalizado)) {
                    System.out.println("🔍 [Normalización] '" + nombreCatCrudo + "' se convirtió en '" + nombreCatNormalizado + "'");
                }

                Categoria categoria = mapaCategorias.get(nombreCatNormalizado);

                if (categoria == null) {
                    // Si no existe, creamos la categoría con el nombre estandarizado (ej: INCENDIO)
                    categoria = new Categoria(nombreCatNormalizado);
                    em.persist(categoria);
                    mapaCategorias.put(nombreCatNormalizado, categoria);
                    System.out.println("✨ Nueva categoría registrada: " + nombreCatNormalizado + " (Origen era: " + nombreCatCrudo + ")");
                }

                Origen origenEnum = parsearOrigen(dto.getOrigen());
                TipoFuente tipoFuente = (origenEnum == Origen.DATASET) ? TipoFuente.ESTATICA : TipoFuente.DINAMICA;
                Fuente fuente = null;
                if (dto.getUrlFuente() != null) {
                    fuente = asegurarFuente(em, dto.getUrlFuente(), tipoFuente);
                }


                Hecho hecho = new Hecho(
                        dto.getTitulo(),
                        dto.getDescripcion(),
                        dto.getFechaHecho(),
                        ubicacion,
                        categoria,
                        origenEnum
                );
                hecho.setVisible(true);
                hecho.setEstado(EstadoHecho.ACEPTADA);
                hecho.setFuente(fuente);

                normalizadorFecha.normalizar(hecho);

                if (dto.getContenidosMultimedia() != null) {
                    for (ConexionCargadores.ContenidoMultimediaDTO mDto : dto.getContenidosMultimedia()) {
                        ContenidoMultimedia m = new ContenidoMultimedia();
                        m.setNombre(mDto.getNombre());
                        m.setTipoMime(mDto.getTipoMime());
                        m.setUrl(mDto.getUrl());
                        hecho.agregarMultimedia(m);
                    }
                }

                em.persist(hecho);
                titulosExistentes.add(hecho.getTitulo());
                guardadosTotal++;

                // --- F. Commit Parcial (Batch) ---
                if (guardadosTotal % BATCH_SIZE == 0) {
                    em.flush();
                    em.clear();

                    tx.commit();
                    tx.begin();
                    System.out.println("💾 [Progreso] " + guardadosTotal + " hechos guardados en DB. Memoria limpiada.");

                    mapaCategorias = repoCategorias.findAllAsMap();
                    mapaUbicaciones = repoUbicaciones.findAllAsMap();
                }
            }

            tx.commit();
            System.out.println("✅ Transacción finalizada. Total guardados: " + guardadosTotal);

        } catch (Exception e) {
            if (tx != null && tx.isActive()) tx.rollback();
            System.err.println("❌ Error crítico en carga: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (em != null) em.close();
        }

        System.out.println("🏁 [TareasDeCarga] Fin. Llamadas API: " + llamadasApi);
    }

    private static Origen parsearOrigen(String origenStr) {
        try {
            return Origen.valueOf(origenStr.toUpperCase());
        } catch (Exception e) {
            return Origen.CONTRIBUYENTE;
        }
    }


    private static Fuente asegurarFuente(EntityManager em, String nombreFile, TipoFuente tipo) {
        try {
            // Intentamos buscar en el contexto actual
            return em.createQuery("FROM Fuente f where f.url = :n and f.tipoFuente = :t", Fuente.class)
                    .setParameter("n", nombreFile)
                    .setParameter("t", tipo)
                    .setMaxResults(1)
                    .getSingleResult();
        } catch (NoResultException e) {
            Fuente f = new Fuente();
            f.setUrl(nombreFile);
            f.setTipo(tipo);
            f.setReprocesar(false);
            em.persist(f);
            return f;
        }
    }
}