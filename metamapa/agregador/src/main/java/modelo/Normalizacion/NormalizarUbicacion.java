package modelo.Normalizacion;

import modelo.Colecciones.ExternalUbicacion;
import modelo.Colecciones.Hecho;
import modelo.Colecciones.Ubicacion;
import persistencia.RepositorioUbicaciones;
import java.util.HashMap;
import java.util.Map;


    public class NormalizarUbicacion implements Normalizador {

        // Mapa de sinónimos para ubicaciones
        private static final Map<String, String> mapaSinonimos = new HashMap<>();

        static {

            mapaSinonimos.put("ARG", "ARGENTINA");
            mapaSinonimos.put("REPÚBLICA ARGENTINA", "ARGENTINA");
            mapaSinonimos.put("BRASIL", "BRASIL"); // (BR en mayúsculas ya es BRASIL)


            mapaSinonimos.put("CABA", "CIUDAD AUTONOMA DE BUENOS AIRES");
            mapaSinonimos.put("CAPITAL FEDERAL", "CIUDAD AUTONOMA DE BUENOS AIRES");
            mapaSinonimos.put("BS AS", "BUENOS AIRES");
            mapaSinonimos.put("BS. AS.", "BUENOS AIRES");
            mapaSinonimos.put("SANTA FE (CAPITAL)", "SANTA FE");

        }

        private RepositorioUbicaciones repoUbicaciones;

        public NormalizarUbicacion(RepositorioUbicaciones repoUbicaciones) {
            this.repoUbicaciones = repoUbicaciones;
        }


        @Override
        public String normalizar(String cadena) {
            if (cadena == null || cadena.trim().isEmpty()) {
                return ""; // Usamos string vacío como estándar para nulos
            }
            // 1. Convertimos a mayúsculas SOLO para buscar en el mapa (clave)
            String key = cadena.toUpperCase().trim();

            // 2. Si existe un sinónimo bonito, lo usamos
            if (mapaSinonimos.containsKey(key)) {
                return mapaSinonimos.get(key);
            }

            // 3. Si no es sinónimo, devolvemos el original (Preservando "Vicente López")
            return cadena.trim();

        }


        @Override
        public void normalizar(Hecho hecho) {
            Ubicacion u = hecho.getUbicacion();
            if (u == null) return;


            // Si tiene coordenadas pero le faltan datos de texto, consultamos la API
            if (u.getLatitud() != null && u.getLongitud() != null) {
                boolean faltaInfo = (u.getPais() == null || u.getPais().isEmpty()) ||
                        (u.getProvincia() == null || u.getProvincia().isEmpty());

                if (faltaInfo) {
                    try {
                        System.out.println("🌍 Consultando API para coordenadas: " + u.getLatitud() + ", " + u.getLongitud());

                        Ubicacion infoExtra = ExternalUbicacion.getInstancia()
                                .obtenerUbicacionNormalizada(u.getLatitud(), u.getLongitud());

                        if (infoExtra != null) {
                            if (u.getPais() == null || u.getPais().isEmpty()) u.setPais(infoExtra.getPais());
                            if (u.getProvincia() == null || u.getProvincia().isEmpty()) u.setProvincia(infoExtra.getProvincia());
                            if (u.getLocalidad() == null || u.getLocalidad().isEmpty()) u.setLocalidad(infoExtra.getLocalidad());
                            System.out.println("✅ Ubicación enriquecida: " + u.getLocalidad() + ", " + u.getProvincia());
                        }
                    } catch (Exception e) {
                        System.err.println("⚠️ Fallo al geocodificar: " + e.getMessage());
                    }
                }
            }


            String paisNorm = normalizar(u.getPais());
            String provinciaNorm = normalizar(u.getProvincia());
            String localidadNorm = normalizar(u.getLocalidad());

            u.setPais(paisNorm);
            u.setProvincia(provinciaNorm);
            u.setLocalidad(localidadNorm);


            Ubicacion existente = repoUbicaciones.buscarPorUbicacionEstandarizada(
                    paisNorm, provinciaNorm, localidadNorm);

            if (existente != null) {
                hecho.setUbicacion(existente);
            }
        }
    }

