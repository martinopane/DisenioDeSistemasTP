package modelo.SolicitudEliminacion;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
//import org.mockito.MockitoExtension;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.ArrayList;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;




class SolicitudEliminacionTest {
    @Nested
    @ExtendWith(MockitoExtension.class) // Habilita la inicialización de mocks (ej. @Mock)
    class SolicitudEliminacionValidacionTest {
        @Mock
        private SolicitudEliminacion solicitudMock;

        private List<String> errores;
        @BeforeEach
        void setUp() {
            // Inicializamos una nueva lista de errores antes de cada test
            // para asegurar que los tests no interfieran entre sí.
            errores = new ArrayList<>();
        }
        @Test
        @DisplayName("esValida debe devolver false si la solicitud es nula")
        void testEsValidaConSolicitudNula() {
            // --- Acción ---
            // Llamamos al método estático con un objeto nulo
            boolean esValida = SolicitudEliminacion.esValida(null, errores);

            // --- Verificación (Asserts) ---
            assertFalse(esValida, "El método debe devolver false.");

            // Verificamos que la lista de errores se haya poblado
            assertEquals(1, errores.size(), "La lista debe contener exactamente un error.");

            // Verificamos que el mensaje de error sea el esperado
            assertEquals("La solicitud no puede ser nula.", errores.get(0), "El mensaje de error no coincide.");
        }

        @Test
        @DisplayName("esValida debe devolver true si la solicitud no es nula")
        void testEsValidaConSolicitudCorrecta() {
            // --- Acción ---
            // Llamamos al método estático con un mock (objeto no-nulo)
            boolean esValida = SolicitudEliminacion.esValida(solicitudMock, errores);

            // --- Verificación (Asserts) ---
            assertTrue(esValida, "El método debe devolver true.");

            // Verificamos que la lista de errores permanezca vacía
            assertTrue(errores.isEmpty(), "La lista de errores debería estar vacía.");
        }
    }
}