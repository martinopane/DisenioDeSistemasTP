package modelo.Normalizacion;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class NormalizadorTest {

    @Test
    @DisplayName("NormalizarCategoria debe unificar sinónimos y formatear texto")
    public void testNormalizarCategoria() {

        NormalizarCategoria normalizador = new NormalizarCategoria(null);

        // Caso 1: Sinónimo exacto
        Assertions.assertEquals("INCENDIO", normalizador.normalizar("Fuego"));

        // Caso 2: Plural, espacios y minúsculas
        Assertions.assertEquals("INCENDIO", normalizador.normalizar("  incendios  "));

        // Caso 3: Otro sinónimo definido
        Assertions.assertEquals("SEQUÍA", normalizador.normalizar("Falta de agua"));

        // Caso 4:
        Assertions.assertEquals("INSEGURIDAD", normalizador.normalizar("robo"));

        // Caso 5: Null safety
        Assertions.assertEquals("Otros",normalizador.normalizar((String) null));

        // Caso 6: Corte de Luz -> Energía
        Assertions.assertEquals("ALUMBRADO Y ENERGÍA", normalizador.normalizar("se corto la luz en todo el barrio"));

        // Caso 7: Corte de Calle -> Protesta
        Assertions.assertEquals("MANIFESTACIÓN SOCIAL", normalizador.normalizar("hay un piquete y corte total"));

        // Caso 8: Corte de Agua -> Infraestructura
        Assertions.assertEquals("AGUA, CLOACAS Y DRENAJES", normalizador.normalizar("corte de agua imprevisto"));
    }

    @Test
    @DisplayName("NormalizarFecha debe estandarizar el formato de fecha")
    public void testNormalizarFecha() {
        NormalizarFecha normalizador = new NormalizarFecha();

        String input = "15/01/2025";

        String resultado = normalizador.normalizar(input);
        Assertions.assertNotNull(resultado);

    }
}