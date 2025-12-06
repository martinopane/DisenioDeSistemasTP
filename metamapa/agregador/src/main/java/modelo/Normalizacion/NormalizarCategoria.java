package modelo.Normalizacion;

import modelo.Colecciones.Categoria;
import modelo.Colecciones.Hecho;
import persistencia.RepositorioCategorias;

import java.util.HashMap;
import java.util.Map;

public class NormalizarCategoria implements Normalizador {

    private static final Map<String, String> mapaSinonimos = new HashMap<>();

    // Bloque estático para inicializar el mapa
    static {
        // Clave = Término a normalizar (en mayúsculas)
        // Valor = Término estándar
        mapaSinonimos.put("INCENDIOS", "INCENDIO");
        mapaSinonimos.put("FUEGO", "INCENDIO");
        mapaSinonimos.put("INCENDIO FORESTAL", "INCENDIO");

        mapaSinonimos.put("SEQUIA", "SEQUÍA"); // Para unificar acentos
        mapaSinonimos.put("FALTA DE AGUA", "SEQUÍA");

        mapaSinonimos.put("DERRAME DE PETROLEO", "DERRAME");
        mapaSinonimos.put("DERRAME QUIMICO", "DERRAME");

        // ... agregar todas las variaciones que encuentres ...
    }

    private RepositorioCategorias repoCategorias;

    public NormalizarCategoria(RepositorioCategorias repoCategorias) {
        this.repoCategorias = repoCategorias;
    }

    @Override
    public String normalizar(String cadena) {
        if (cadena == null) return null;

        String nombreNormalizado = cadena.toUpperCase().trim();

        // Aplicamos el mapa de sinónimos.
        // getOrDefault devuelve el valor estándar si existe, o el valor original si no.
        return mapaSinonimos.getOrDefault(nombreNormalizado, nombreNormalizado);
    }

    @Override
    public void normalizar(Hecho hecho) {
        if (hecho.getCategoria() == null || hecho.getCategoria().getNombre() == null) {
            return; // No hay nada que normalizar
        }

        String nombreCategoriaActual = hecho.getCategoria().getNombre();

        String nombreNormalizado = nombreCategoriaActual.toUpperCase().trim();



        Categoria categoriaPersistida = repoCategorias.buscarPorNombre(nombreNormalizado);

        if (categoriaPersistida == null) {

            System.out.println("Categoría no encontrada. Creando: " + nombreNormalizado);
            hecho.setCategoria(new Categoria(nombreNormalizado));
        } else {

            System.out.println("Categoría encontrada. Asociando: " + categoriaPersistida.getNombre());
            hecho.setCategoria(categoriaPersistida);
        }
    }
}