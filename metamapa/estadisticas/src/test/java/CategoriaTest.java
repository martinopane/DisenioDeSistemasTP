import Modelo.Categoria;
import Modelo.Hecho;
import Modelo.Provincia;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;

public class CategoriaTest {

    @Test
    @DisplayName("Debe crear e incrementar estadísticas por provincia y hora al procesar un hecho")
    public void testCalcularEstadisticas() {
        // 1. Setup: Preparamos la Categoria y la Provincia
        Categoria categoria = new Categoria("Incendios");
        // Aseguramos que las listas estén vacías (aunque el constructor lo hace, es bueno ser explícito en tests)
        categoria.setEstadisticasProvincias(new ArrayList<>());
        categoria.setEstadisticaHoras(new ArrayList<>());

        Provincia cordoba = new Provincia("Cordoba");


        Date fechaHecho = new Date();
        fechaHecho.setHours(10);

        Hecho hecho = new Hecho();
        hecho.setId(1);
        hecho.setCategoria(categoria);
        hecho.setProvincia(cordoba);
        hecho.setFechaHecho(fechaHecho);


        categoria.calcularEstadisticas(hecho);


        Assertions.assertEquals(1, categoria.getEstadisticasProvincias().size(), "Debería haber 1 registro de provincia");
        Assertions.assertEquals(1, categoria.getEstadisticaHoras().size(), "Debería haber 1 registro de hora");


        Assertions.assertEquals("Cordoba", categoria.getEstadisticasProvincias().get(0).getProvincia().getNombre());
        Assertions.assertEquals(1, categoria.getEstadisticasProvincias().get(0).getCantidad()); // Cantidad 1
        Assertions.assertEquals(10, categoria.getEstadisticaHoras().get(0).getHora());

        // 4. Ejecución (Segunda vez: ocurre otro hecho igual)

        categoria.calcularEstadisticas(hecho);

        Assertions.assertEquals(1, categoria.getEstadisticasProvincias().size());
        Assertions.assertEquals(2, categoria.getEstadisticasProvincias().get(0).getCantidad(), "La cantidad debería haber subido a 2");
        Assertions.assertEquals(2, categoria.getEstadisticaHoras().get(0).getCantidad());
    }
}