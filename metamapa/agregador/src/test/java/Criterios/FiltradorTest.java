package Criterios;

import modelo.Colecciones.Categoria;
import modelo.Colecciones.Hecho;
import modelo.Criterios.CriterioCategoria;
import modelo.Criterios.CriterioDePertenencia;
import modelo.Criterios.CriterioTitulo;
import modelo.Criterios.Filtrador;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Prueba unitaria para el Filtrador.
 * Este test no usa Mocks, es lógica pura.
 */
public class FiltradorTest {

    private Filtrador filtrador;;
    private List<Hecho> listaDeHechos;

    private Hecho hechoIncendio;
    private Hecho hechoSequia;
    private Hecho hechoInundacion;

    @BeforeEach
    void setUp() {
        // 1. Instanciamos el filtrador (que es un Singleton)
        filtrador = filtrador.getInstancia();

        // 2. Creamos categorías de prueba
        Categoria catIncendio = new Categoria("INCENDIO");
        Categoria catSequia = new Categoria("SEQUIA");

        // 3. Creamos Hechos de prueba (objetos reales)
        hechoIncendio = new Hecho();
        hechoIncendio.setTitulo("Fuego en el bosque");
        hechoIncendio.setCategoria(catIncendio);

        hechoSequia = new Hecho();
        hechoSequia.setTitulo("Falta de agua");
        hechoSequia.setCategoria(catSequia);

        hechoInundacion = new Hecho();
        hechoInundacion.setTitulo("Agua en la ciudad");
        hechoInundacion.setCategoria(catIncendio); // OJO: Le pongo INCENDIO para un test combinado

        // 4. Creamos la lista "universo"
        listaDeHechos = List.of(hechoIncendio, hechoSequia, hechoInundacion);
    }

    @Test
    @DisplayName("Debe filtrar por CriterioCategoria 'SEQUIA'")
    void testFiltrarPorCategoriaSequia() {

        CriterioDePertenencia criterio = new CriterioCategoria("SEQUIA");
        List<CriterioDePertenencia> criterios = List.of(criterio);


        List<Hecho> resultado = filtrador.filtrarHechos(listaDeHechos, criterios);


        assertEquals(1, resultado.size(), "Debería haber solo 1 resultado");
        assertEquals(hechoSequia, resultado.get(0), "El resultado debe ser el hecho de sequía");
    }

    @Test
    @DisplayName("Debe filtrar por CriterioTitulo 'Agua'")
    void testFiltrarPorTitulo() {

        CriterioDePertenencia criterio = new CriterioTitulo("Agua");
        List<CriterioDePertenencia> criterios = List.of(criterio);


        List<Hecho> resultado = filtrador.filtrarHechos(listaDeHechos, criterios);


        assertEquals(2, resultado.size(), "Debería encontrar 'Falta de agua' y 'Agua en la ciudad'");
        assertTrue(resultado.contains(hechoSequia));
        assertTrue(resultado.contains(hechoInundacion));
    }

    @Test
    @DisplayName("Debe filtrar por Criterios combinados (Titulo 'Agua' Y Categoria 'INCENDIO')")
    void testFiltrarCombinado() {

        CriterioDePertenencia critTitulo = new CriterioTitulo("Agua");
        CriterioDePertenencia critCategoria = new CriterioCategoria("INCENDIO");

        List<CriterioDePertenencia> criterios = List.of(critTitulo, critCategoria);


        List<Hecho> resultado = filtrador.filtrarHechos(listaDeHechos, criterios);


        assertEquals(1, resultado.size());
        assertEquals(hechoInundacion, resultado.get(0));
    }

    @Test
    @DisplayName("Debe devolver todos los hechos si la lista de criterios está vacía")
    void testFiltrarSinCriterios() {

        List<CriterioDePertenencia> criteriosVacios = new ArrayList<>();


        List<Hecho> resultado = filtrador.filtrarHechos(listaDeHechos, criteriosVacios);


        assertEquals(3, resultado.size(), "Debe devolver la lista completa");
    }
}