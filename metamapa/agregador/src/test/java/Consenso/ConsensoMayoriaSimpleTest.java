package Consenso;
import modelo.Colecciones.Fuentes.Fuente;
import modelo.Colecciones.Hecho;
import modelo.Consenso.ConsensoMayoriaSimple;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import static org.mockito.Mockito.any;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
public class ConsensoMayoriaSimpleTest {

    private ConsensoMayoriaSimple consenso;
    @Mock
    private Hecho hechoMock;
    @Mock
    private Fuente fuenteMock1;
    @Mock
    private Fuente fuenteMock2;
    @Mock
    private Fuente fuenteMock3;

    @BeforeEach
    void setUp() {
        consenso = new ConsensoMayoriaSimple();
    }

    @Test
    @DisplayName("Debe dar Consenso (true) si 2 de 3 fuentes lo reportan")
    void testConsensoMayoriaExitosa() {
        List<Fuente> fuentes = List.of(fuenteMock1, fuenteMock2, fuenteMock3);

        lenient().when(fuenteMock1.mismoHecho(any(Hecho.class))).thenReturn(true);
        lenient().when(fuenteMock2.mismoHecho(any(Hecho.class))).thenReturn(true);
        lenient().when(fuenteMock3.mismoHecho(any(Hecho.class))).thenReturn(false);

        boolean resultado = consenso.consensuado(hechoMock, fuentes);
        assertTrue(resultado, "Debe ser 'true' (2 de 3 es mayoría)");
    }

    @Test
    @DisplayName("Debe NO dar Consenso (false) si 1 de 3 fuentes lo reporta")
    void testConsensoMayoriaFalla() {
        List<Fuente> fuentes = List.of(fuenteMock1, fuenteMock2, fuenteMock3);


        lenient().when(fuenteMock1.mismoHecho(any(Hecho.class))).thenReturn(true);
        lenient().when(fuenteMock2.mismoHecho(any(Hecho.class))).thenReturn(false);
        lenient().when(fuenteMock3.mismoHecho(any(Hecho.class))).thenReturn(false);

        boolean resultado = consenso.consensuado(hechoMock, fuentes);
        assertFalse(resultado, "Debe ser 'false' (1 de 3 no es mayoría)");
    }

    @Test
    @DisplayName("Debe NO dar Consenso (false) si 2 de 4 fuentes lo reportan (empate)")
    void testConsensoMayoriaEmpate() {
        Fuente fuenteMock4 = mock(Fuente.class);
        List<Fuente> fuentes = List.of(fuenteMock1, fuenteMock2, fuenteMock3, fuenteMock4);


        lenient().when(fuenteMock1.mismoHecho(any(Hecho.class))).thenReturn(true);
        lenient().when(fuenteMock2.mismoHecho(any(Hecho.class))).thenReturn(true);
        lenient().when(fuenteMock3.mismoHecho(any(Hecho.class))).thenReturn(false);
        lenient().when(fuenteMock4.mismoHecho(any(Hecho.class))).thenReturn(false);

        boolean resultado = consenso.consensuado(hechoMock, fuentes);
        assertFalse(resultado, "Debe ser 'false' (2 de 4 es empate, no mayoría)");
    }

    @Test
    @DisplayName("Debe NO dar Consenso (false) si la lista de fuentes está vacía")
    void testConsensoListaVacia() {
        List<Fuente> fuentesVacias = List.of();
        boolean resultado = consenso.consensuado(hechoMock, fuentesVacias);
        assertFalse(resultado, "Debe ser 'false' si no hay fuentes");
    }
}