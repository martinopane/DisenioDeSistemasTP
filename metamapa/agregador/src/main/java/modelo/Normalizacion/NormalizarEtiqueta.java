package modelo.Normalizacion;

import modelo.Colecciones.Etiqueta;
import modelo.Colecciones.Hecho;
import persistencia.RepositorioEtiquetas;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NormalizarEtiqueta implements Normalizador {

    private static final Map<String, String> mapaSinonimos = new HashMap<>();

    static {
        // Sinónimos comunes (los que ya tenías)
        mapaSinonimos.put("FUEGO", "INCENDIO");
        mapaSinonimos.put("INCENDIOS", "INCENDIO");
        mapaSinonimos.put("QUIMICO", "DERRAME");
        mapaSinonimos.put("PETROLEO", "DERRAME");
        mapaSinonimos.put("POLUCION", "CONTAMINACIÓN");
        mapaSinonimos.put("CONTAMINACION", "CONTAMINACIÓN");
        mapaSinonimos.put("SEQUIA", "SEQUÍA");
        mapaSinonimos.put("FALTA DE AGUA", "SEQUÍA");
    }

    private RepositorioEtiquetas repoEtiquetas;

    public NormalizarEtiqueta(RepositorioEtiquetas repoEtiquetas) {
        this.repoEtiquetas = repoEtiquetas;
    }

    @Override
    public String normalizar(String cadena) {
        if (cadena == null) return null;

        String nombreNormalizado = cadena.toUpperCase().trim();
        return mapaSinonimos.getOrDefault(nombreNormalizado, nombreNormalizado);
    }

    @Override
    public void normalizar(Hecho hecho) {
        if (hecho.getEtiquetas() == null || hecho.getEtiquetas().isEmpty()) {
            return;
        }

        List<Etiqueta> etiquetasNormalizadas = new ArrayList<>();

        List<Etiqueta> etiquetasOriginales = new ArrayList<>(hecho.getEtiquetas());

        for (Etiqueta etiquetaActual : etiquetasOriginales) {

            if (etiquetaActual == null || etiquetaActual.getNombreEtiqueta() == null) continue;

            String nombreNormalizado = normalizar(etiquetaActual.getNombreEtiqueta());


            Etiqueta etiquetaPersistida = repoEtiquetas.buscarPorNombre(nombreNormalizado);

            if (etiquetaPersistida == null) {

                Etiqueta nuevaEtiqueta = new Etiqueta(nombreNormalizado);
                System.out.println("Etiqueta no encontrada. Creando: " + nombreNormalizado);
                etiquetasNormalizadas.add(nuevaEtiqueta);
            } else {

                System.out.println("Etiqueta encontrada. Asociando: " + etiquetaPersistida.getNombreEtiqueta());
                etiquetasNormalizadas.add(etiquetaPersistida);
            }
        }
        hecho.setEtiquetas(etiquetasNormalizadas);
    }
}
