package modelo.Agregador;

import jakarta.persistence.NoResultException;
import modelo.Colecciones.*;
import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Fuentes.TipoFuente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import modelo.Colecciones.Hecho;
import persistencia.*;

import java.util.*;

public class TareasDeCarga {


    private static final int BATCH_SIZE = 20;

    private static class UbicacionEnriquecidaTemp {
        String pais;
        String provincia;
        String localidad;

        public UbicacionEnriquecidaTemp(String pais, String provincia, String localidad) {
            this.pais = pais;
            this.provincia = provincia;
            this.localidad = localidad;
        }
    }

    public static void ejecutarCargas() {
        System.out.println("🚀 [TareasDeCarga] Iniciando proceso de carga...");

        ConexionCargadores conexion = new ConexionCargadores();




        List<ConexionCargadores.HechoDTO> hechosDinamicosDTO = conexion.obtenerHechosDinamica();
        System.out.println("📥 Obtenidos " + hechosDinamicosDTO.size() + " hechos dinámicos.");

        List<ConexionCargadores.HechoDTO> hechosEstaticosDTO = conexion.obtenerHechosEstatica();
        System.out.println("📥 Obtenidos " + hechosEstaticosDTO.size() + " hechos estáticos.");

        List<ConexionCargadores.HechoDTO> todosHechosDTO = new ArrayList<>(hechosDinamicosDTO);
        todosHechosDTO.addAll(hechosEstaticosDTO);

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


        System.out.println("🌍 Iniciando enriquecimiento de ubicaciones (SIN conexión a DB)...");
        int llamadasApi = 0;

        for (ConexionCargadores.HechoDTO dto : todosHechosDTO) {

            if (dto.getTitulo() == null || titulosExistentes.contains(dto.getTitulo()) || dto.getLatitud() == null || dto.getLongitud() == null) {
                continue;
            }

            String coordsKey = dto.getLatitud() + "," + dto.getLongitud();


            if (!mapaUbicaciones.containsKey(coordsKey) && !cacheApiTemp.containsKey(coordsKey)) {
                try {

                    Ubicacion ubiApi = servicioUbicacion.obtenerUbicacionNormalizada(dto.getLatitud(), dto.getLongitud());

                    cacheApiTemp.put(coordsKey, new UbicacionEnriquecidaTemp(ubiApi.getPais(), ubiApi.getProvincia(), ubiApi.getLocalidad()));
                    llamadasApi++;


                    Thread.sleep(1000);

                } catch (Exception e) {
                    System.err.println("⚠️ Fallo API ubicación para " + coordsKey + ": " + e.getMessage());
                    cacheApiTemp.put(coordsKey, new UbicacionEnriquecidaTemp("Desconocido", "Desconocido", "Desconocida"));
                }
            }
        }
        System.out.println("🌍 Enriquecimiento terminado. " + llamadasApi + " llamadas a API realizadas.");



        System.out.println("💾 Iniciando persistencia masiva...");

        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        int hechosGuardados = 0;

        try {
            tx.begin();

            for (ConexionCargadores.HechoDTO dto : todosHechosDTO) {


                if (dto.getTitulo() == null || dto.getTitulo().trim().isEmpty() || titulosExistentes.contains(dto.getTitulo())) {
                    continue;
                }


                Origen origenEnum = parsearOrigen(dto.getOrigen());
                TipoFuente tipoFuente = (origenEnum == Origen.DATASET) ? TipoFuente.ESTATICA : TipoFuente.DINAMICA;

                Fuente fuente = null;
                if (dto.getUrlFuente() != null) {
                    fuente = asegurarFuente(em, dto.getUrlFuente(), tipoFuente);
                }

                String nombreCat = (dto.getCategoriaNombre() != null) ? dto.getCategoriaNombre() : "Desconocida";
                Categoria categoria = mapaCategorias.get(nombreCat);
                if (categoria == null) {
                    categoria = new Categoria(nombreCat);
                    em.persist(categoria);
                    mapaCategorias.put(nombreCat, categoria);
                }


                Double lat = dto.getLatitud();
                Double lon = dto.getLongitud();
                if (lat == null || lon == null) continue;

                String key = lat + "," + lon;
                Ubicacion ubicacion = mapaUbicaciones.get(key);

                if (ubicacion == null) {
                    ubicacion = new Ubicacion(lat, lon);


                    UbicacionEnriquecidaTemp datosApi = cacheApiTemp.get(key);
                    if (datosApi != null) {
                        ubicacion.setPais(datosApi.pais);
                        ubicacion.setProvincia(datosApi.provincia);
                        ubicacion.setLocalidad(datosApi.localidad);
                    } else {
                        ubicacion.setPais("Desconocido"); // Fallback
                    }

                    em.persist(ubicacion);
                    mapaUbicaciones.put(key, ubicacion);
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
                hechosGuardados++;


                if (hechosGuardados % BATCH_SIZE == 0) {
                    em.flush();
                    em.clear();

                }
            }

            tx.commit();
            System.out.println("✅ Transacción finalizada con éxito.");

        } catch (Exception e) {
            if (tx != null && tx.isActive()) tx.rollback();
            System.err.println("❌ Error en persistencia: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (em != null) em.close();
        }

        System.out.println("🏁 [TareasDeCarga] Fin. Hechos guardados: " + hechosGuardados);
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