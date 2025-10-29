package modelo.Agregador;

import modelo.Colecciones.*;
import modelo.Colecciones.Fuentes.Fuente; // Importar Fuente
import modelo.Colecciones.Fuentes.TipoFuente; // Importar TipoFuente
import persistencia.*; // Importar todos los repositorios
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.ArrayList;
import java.util.List; // Importar List
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors; // Importar Collectors

public class TareasDeCarga {

    private static final int BATCH_SIZE = 50;

    // Renombramos el método para que sea genérico
    public static void ejecutarCargas() {
        System.out.println("Iniciando tarea de carga desde TODAS las fuentes...");

        // 1. OBTENER DATOS CRUDOS (DTOs) DE TODAS LAS FUENTES
        ConexionCargadores conexion = new ConexionCargadores();

        List<ConexionCargadores.HechoDTO> hechosEstaticosDTO = conexion.obtenerHechosEstatica();
        System.out.println("Se obtuvieron " + hechosEstaticosDTO.size() + " hechos estáticos.");

        List<ConexionCargadores.HechoDTO> hechosDinamicosDTO = conexion.obtenerHechosDinamica(); // <-- NUEVA LLAMADA
        System.out.println("Se obtuvieron " + hechosDinamicosDTO.size() + " hechos dinámicos.");

        // Combinar ambas listas
        List<ConexionCargadores.HechoDTO> todosHechosDTO = new ArrayList<>(hechosEstaticosDTO);
        todosHechosDTO.addAll(hechosDinamicosDTO);

        if (todosHechosDTO.isEmpty()) {
            System.out.println("No se encontraron nuevos hechos en ninguna fuente. Tarea finalizada.");
            return;
        }
        System.out.println("Total hechos a procesar: " + todosHechosDTO.size() + ". Optimizando la validación...");


        // 2. OPTIMIZACIÓN: Cargar cachés de validación (igual que antes)
        RepositorioHechos repoHechos = RepositorioHechos.getInstancia();
        Set<String> titulosExistentes = repoHechos.findAllTitulos();
        System.out.println("Caché de Títulos cargada: " + titulosExistentes.size() + " existentes.");

        RepositorioCategorias repoCategorias = RepositorioCategorias.getInstancia();
        Map<String, Categoria> mapaCategorias = repoCategorias.findAllAsMap();
        System.out.println("Caché de Categorías cargada: " + mapaCategorias.size() + " existentes.");

        RepositorioUbicaciones repoUbicaciones = RepositorioUbicaciones.getInstancia();
        Map<String, Ubicacion> mapaUbicaciones = repoUbicaciones.findAllAsMap();
        System.out.println("Caché de Ubicaciones cargada: " + mapaUbicaciones.size() + " existentes.");

        // --- NUEVO: Cache para Fuentes ---
        RepositorioFuentes repoFuentes = RepositorioFuentes.get();
        Map<TipoFuente, Fuente> mapaFuentes = repoFuentes.findAllAsMap();
        System.out.println("Caché de Fuentes cargada: " + mapaFuentes.size() + " existentes.");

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

                // 3.2. Normalizar Origen (Convertir String a Enum)
                Origen origenEnum;
                try {
                    origenEnum = Origen.valueOf(dto.getOrigen().toUpperCase());
                } catch (IllegalArgumentException | NullPointerException e) {
                    System.err.println("Origen inválido: " + dto.getOrigen() + ". Usando CONTRIBUYENTE.");
                    // --- CORRECCIÓN LÍNEA 87 (Mantenemos tu cambio) ---
                    origenEnum = Origen.CONTRIBUYENTE;
                }

                // 3.3. Normalizar Fuente (NUEVO)
                TipoFuente tipoFuenteDto;
                if (origenEnum == Origen.DATASET) {
                    tipoFuenteDto = TipoFuente.ESTATICA;
                } else if (origenEnum == Origen.CONTRIBUYENTE) {
                    tipoFuenteDto = TipoFuente.DINAMICA;
                } else {
                    // Si hay otros orígenes (PROXY, MANUAL), añádelos aquí
                    System.err.println("No se pudo determinar TipoFuente para Origen: " + origenEnum + ". Omitiendo hecho.");
                    continue;
                }
                Fuente fuenteNormalizada = asegurarFuente(em, mapaFuentes, tipoFuenteDto);


                // 3.4. Normalizar Categoría
                String nombreCategoria = dto.getCategoriaNombre(); // Usar el getter inteligente del DTO
                if (nombreCategoria == null) nombreCategoria = "Desconocida";

                Categoria categoriaNormalizada = mapaCategorias.get(nombreCategoria);
                if (categoriaNormalizada == null) {
                    categoriaNormalizada = new Categoria(nombreCategoria); // Asumiendo constructor con nombre
                    em.persist(categoriaNormalizada);
                    mapaCategorias.put(nombreCategoria, categoriaNormalizada);
                }

                // 3.5. Normalizar Ubicación
                Double lat = dto.getLatitud(); // Usar getter inteligente
                Double lon = dto.getLongitud(); // Usar getter inteligente

                if (lat == null || lon == null) {
                    System.err.println("Hecho omitido (coordenadas nulas): " + dto.getTitulo());
                    continue; // Saltar si no hay coordenadas
                }

                // --- ¡CORRECCIÓN LÍNEA 127! ---
                // Replicamos la lógica del método de instancia getCoordenadasKey() de Ubicacion.java
                String coordsKey = lat + "," + lon;
                Ubicacion ubicacionNormalizada = mapaUbicaciones.get(coordsKey);

                if (ubicacionNormalizada == null) {
                    // No está en caché, la creamos
                    ubicacionNormalizada = new Ubicacion(lat, lon);

                    // (Opcional) Enriquecer con API externa
                    try {
                        Ubicacion ubiEnriquecida = servicioUbicacion.obtenerUbicacionNormalizada(lat, lon);
                        ubicacionNormalizada.setPais(ubiEnriquecida.getPais());
                        ubicacionNormalizada.setProvincia(ubiEnriquecida.getProvincia());
                        apiCalls++;
                    } catch (Exception e) {
                        System.err.println("Fallo API ubicación: " + e.getMessage());
                    }

                    em.persist(ubicacionNormalizada);
                    mapaUbicaciones.put(coordsKey, ubicacionNormalizada);
                }


                // 3.6. Crear la entidad Hecho (del agregador)
                Hecho hecho = new Hecho(
                        dto.getTitulo(),
                        dto.getDescripcion(),
                        dto.getFechaHecho(),
                        ubicacionNormalizada,
                        categoriaNormalizada,
                        origenEnum
                );
                hecho.setFuente(fuenteNormalizada); // Asignar la fuente

                // 3.7. Persistir y manejar BATCH
                em.persist(hecho); // Usamos persist porque el Hecho es nuevo
                hechosNuevos++;
                titulosExistentes.add(hecho.getTitulo()); // Actualizar caché de títulos

                if (hechosNuevos % BATCH_SIZE == 0) {
                    System.out.println("Procesando lote... " + hechosNuevos + " hechos guardados.");
                    tx.commit(); // Confirmar lote
                    tx.begin(); // Empezar nueva transacción
                    // Limpiar el caché de persistencia de primer nivel
                    em.clear();
                    // Recargar cachés (opcional, pero más seguro si las relaciones se complican)
                    // mapaCategorias = repoCategorias.findAllAsMap();
                    // mapaUbicaciones = repoUbicaciones.findAllAsMap();
                    // mapaFuentes = repoFuentes.findAllAsMap();
                }
            }

            tx.commit(); // Commit final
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

    // Método helper para buscar o crear fuentes DENTRO de la transacción
    private static Fuente asegurarFuente(EntityManager em, Map<TipoFuente, Fuente> mapaFuentes, TipoFuente tipo) {
        Fuente fuente = mapaFuentes.get(tipo);
        if (fuente == null) {
            System.out.println("Fuente no encontrada en caché/BD para tipo: " + tipo + ". Creando...");
            fuente = new Fuente();
            fuente.setTipoFuente(tipo);
            em.persist(fuente); // Persistir dentro de la transacción actual
            mapaFuentes.put(tipo, fuente); // Añadir al caché local
        } else {
            // Si la fuente viene del caché pero no está gestionada por la sesión actual, hacer merge
            if (!em.contains(fuente)) {
                fuente = em.merge(fuente);
            }
        }
        return fuente;
    }
}