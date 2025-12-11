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
        Assertions.assertEquals("INCENDIO", normalizador.normalizar("FUEGO"));

        // Caso 2: Plural, espacios y minúsculas
        Assertions.assertEquals("INCENDIO", normalizador.normalizar("  incendios  "));

        // Caso 3: Otro sinónimo definido
        Assertions.assertEquals("SEQUÍA", normalizador.normalizar("falta de agua"));

        // Caso 4: Sin mapeo (debe devolver el texto en mayúsculas)
        Assertions.assertEquals("ROBO", normalizador.normalizar("robo"));

        // Caso 5: Null safety
        Assertions.assertNull(normalizador.normalizar((String) null));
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