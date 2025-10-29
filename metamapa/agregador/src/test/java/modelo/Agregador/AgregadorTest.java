package modelo.Agregador;
import modelo.Criterios.Filtrador;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Field;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.*;
@ExtendWith(MockitoExtension.class)
class AgregadorTest {
    // Variables para gestionar los mocks estáticos
    private MockedStatic<Filtrador> filtradorMockedStatic;
    private MockedStatic<TareasDeCarga> tareasMockedStatic;

    /**
     * Antes de cada test, reseteamos el singleton 'Agregador.instancia' a null.
     * Esto asegura que Agregador.getInstancia() llame al constructor
     * y podamos probar su inicialización.
     */
    @BeforeEach
    void resetSingletonAgregador() throws Exception {
        Field instanciaField = Agregador.class.getDeclaredField("instancia");
        instanciaField.setAccessible(true);
        instanciaField.set(null, null);
    }

    /**
     * Después de cada test, cerramos los mocks estáticos.
     * Es crucial para que los mocks no "contaminen" otros tests.
     */
    @AfterEach
    void cerrarMocksEstaticos() {
        if (filtradorMockedStatic != null) {
            filtradorMockedStatic.close();
        }
        if (tareasMockedStatic != null) {
            tareasMockedStatic.close();
        }
    }

    @Test
    @DisplayName("run() debe llamar a TareasDeCarga.ejecutarCargaEstatica() exactamente una vez")
    void testRunLlamaAEjecutarCargaEstatica() {

        // --- Setup (Preparación) ---

        // 1. Mockeamos el singleton Filtrador (porque el constructor de Agregador lo llama)
        Filtrador filtradorMock = Mockito.mock(Filtrador.class);
        filtradorMockedStatic = Mockito.mockStatic(Filtrador.class);
        when(Filtrador.getInstancia()).thenReturn(filtradorMock);

        // 2. Mockeamos la clase TareasDeCarga (que es la que queremos verificar)
        tareasMockedStatic = Mockito.mockStatic(TareasDeCarga.class);

        // 3. Obtenemos la instancia del Agregador (ahora se ejecutará el constructor)
        Agregador agregador = Agregador.getInstancia();

        // --- Acción ---
        agregador.run(); // Ejecutamos el método que queremos probar

        // --- Verificación (Assert) ---

        // Verificamos que el método estático ejecutarCargaEstatica()
        // fue llamado exactamente 1 vez.
        tareasMockedStatic.verify(
                TareasDeCarga::ejecutarCargaEstatica,
                times(1)
        );
    }
}