package modelo.Normalizacion;

import modelo.Colecciones.Categoria;
import modelo.Colecciones.Hecho;
import persistencia.RepositorioCategorias;
import java.util.Map;

public class NormalizarCategoria implements Normalizador {

    // acá iría el mapa de sinónimos
    // TODO

    private RepositorioCategorias repoCategorias;

    public NormalizarCategoria(RepositorioCategorias repoCategorias) {
        this.repoCategorias = repoCategorias;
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