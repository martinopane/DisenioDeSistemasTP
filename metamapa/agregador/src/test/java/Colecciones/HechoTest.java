package Colecciones;

import modelo.Colecciones.Categoria;

import modelo.Colecciones.Hecho;
import modelo.Colecciones.Ubicacion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Prueba unitaria para la entidad Hecho,
 * enfocada en la lógica de transformación (ej. toMap).
 */
public class HechoTest {

    private Hecho hechoCompleto;
    private Categoria catIncendio;
    private Ubicacion ubiCaba;

    @BeforeEach
    void setUp() {
        // 1. Creamos los objetos dependientes
        catIncendio = new Categoria("INCENDIO");
        ubiCaba = new Ubicacion();
        ubiCaba.setLatitud(-34.60);
        ubiCaba.setLongitud(-58.38);

        // 2. Creamos el Hecho principal
        hechoCompleto = new Hecho();
        hechoCompleto.setId(1L); // Asignamos un ID de prueba
        hechoCompleto.setTitulo("Fuego en CABA");
        hechoCompleto.setDescripcion("Se quemó algo");
        hechoCompleto.setFechaHecho(LocalDate.of(2024, 10, 30));
        hechoCompleto.setCategoria(catIncendio);
        hechoCompleto.setUbicacion(ubiCaba);
    }

    @Test
    @DisplayName("toMap debe convertir un Hecho completo correctamente")
    void testToMapCompleto() {

        Map<String, Object> resultado = hechoCompleto.toMap();


        assertNotNull(resultado);
        assertEquals(1L, resultado.get("id"));
        assertEquals("Fuego en CABA", resultado.get("titulo"));
        assertEquals("Se quemó algo", resultado.get("descripcion"));
        assertEquals(LocalDate.of(2024, 10, 30), resultado.get("fechaHecho"));

        // --- CORRECCIÓN AQUÍ: La categoría ahora es un Mapa, no un String ---
        Object categoriaObj = resultado.get("categoria");
        assertNotNull(categoriaObj, "La categoría no debe ser nula");
        assertTrue(categoriaObj instanceof Map, "La categoría debe ser un objeto (Map)");

        Map<String, Object> categoriaMap = (Map<String, Object>) categoriaObj;
        assertEquals("INCENDIO", categoriaMap.get("nombre"), "El nombre de la categoría debe coincidir");
        // --------------------------------------------------------------------

        assertNotNull(resultado.get("ubicacion"));
        assertTrue(resultado.get("ubicacion") instanceof Map, "La ubicación debe ser un Map");

        Map<String, Double> ubicacionMap = (Map<String, Double>) resultado.get("ubicacion");
        assertEquals(-34.60, ubicacionMap.get("latitud"));
        assertEquals(-58.38, ubicacionMap.get("longitud"));
    }

    @Test
    @DisplayName("toMap debe manejar valores nulos sin crashear")
    void testToMapConNulos() {

        Hecho hechoIncompleto = new Hecho();
        hechoIncompleto.setId(2L);
        hechoIncompleto.setTitulo("Reporte sin datos");

        Map<String, Object> resultado = hechoIncompleto.toMap();


        assertNotNull(resultado);
        assertEquals(2L, resultado.get("id"));
        assertEquals("Reporte sin datos", resultado.get("titulo"));

        assertNull(resultado.get("categoria"), "La categoría nula no debe agregarse");
        assertNull(resultado.get("ubicacion"), "La ubicación nula no debe agregarse");
    }
}