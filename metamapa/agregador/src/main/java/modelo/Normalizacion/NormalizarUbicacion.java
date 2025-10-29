package modelo.Normalizacion;

import modelo.Colecciones.Hecho;
import modelo.Colecciones.Ubicacion;
import persistencia.RepositorioUbicaciones;
import java.util.HashMap;
import java.util.Map;


    public class NormalizarUbicacion implements Normalizador {

        // Mapa de sinónimos para ubicaciones
        private static final Map<String, String> mapaSinonimos = new HashMap<>();

        static {
            // PAÍSES (Ejemplos)
            mapaSinonimos.put("ARG", "ARGENTINA");
            mapaSinonimos.put("REPÚBLICA ARGENTINA", "ARGENTINA");
            mapaSinonimos.put("BRASIL", "BRASIL"); // (BR en mayúsculas ya es BRASIL)

            // CIUDADES / PROVINCIAS (Ejemplos)
            mapaSinonimos.put("CABA", "CIUDAD AUTONOMA DE BUENOS AIRES");
            mapaSinonimos.put("CAPITAL FEDERAL", "CIUDAD AUTONOMA DE BUENOS AIRES");
            mapaSinonimos.put("BS AS", "BUENOS AIRES");
            mapaSinonimos.put("BS. AS.", "BUENOS AIRES");
            mapaSinonimos.put("SANTA FE (CAPITAL)", "SANTA FE");

            // ... agregar más sinónimos según sea necesario ...
        }

        private RepositorioUbicaciones repoUbicaciones;

        public NormalizarUbicacion(RepositorioUbicaciones repoUbicaciones) {
            this.repoUbicaciones = repoUbicaciones;
        }

        /**
         * Normaliza una cadena de ubicación (País, Ciudad o Localidad).
         * Devuelve "" (string vacío) para nulos o vacíos, para consistencia en la BBDD.
         */
        @Override
        public String normalizar(String cadena) {
            if (cadena == null || cadena.trim().isEmpty()) {
                return ""; // Usamos string vacío como estándar para nulos
            }
            String nombreNormalizado = cadena.toUpperCase().trim();
            return mapaSinonimos.getOrDefault(nombreNormalizado, nombreNormalizado);
        }

        /**
         * Normaliza la Ubicacion DENTRO de un objeto Hecho.
         */
        @Override
        public void normalizar(Hecho hecho) {
            Ubicacion ubicacion = hecho.getUbicacion();
            if (ubicacion == null) {
                return; // No hay nada que normalizar
            }

            // 1. Normalizar los strings de la ubicación actual
            String paisNorm = normalizar(ubicacion.getPais());
            String ciudadNorm = normalizar(ubicacion.getCiudad());
            String localidadNorm = normalizar(ubicacion.getLocalidad());

            // 2. Buscar si ya existe una ubicación con esos datos
            Ubicacion ubicacionPersistida = repoUbicaciones.buscarPorUbicacionEstandarizada(
                    paisNorm, ciudadNorm, localidadNorm);

            if (ubicacionPersistida == null) {
                // No existe: esta es una nueva ubicación.
                // Actualizamos el objeto 'ubicacion' actual con los valores normalizados.
                // JPA la persistirá automáticamente gracias al Cascade en Hecho.
                System.out.println("Ubicación no encontrada. Creando: " + paisNorm + ", " + ciudadNorm);
                ubicacion.setPais(paisNorm);
                ubicacion.setCiudad(ciudadNorm);
                ubicacion.setLocalidad(localidadNorm);
            } else {
                // Sí existe: reemplazamos la referencia del hecho por la entidad ya persistida.
                System.out.println("Ubicación encontrada. Asociando: " + ubicacionPersistida.getPais());
                hecho.setUbicacion(ubicacionPersistida);
            }
        }
    }

