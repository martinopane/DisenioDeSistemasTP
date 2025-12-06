package Consenso;
import modelo.Consenso.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ConsensoFactoryTest {

    @Test
    @DisplayName("Factory debe crear ConsensoMayoriaSimple correctamente")
    void testCrearConsensoMayoriaSimple() {

        String tipoConsenso = "MAYORIA_SIMPLE";


        Consenso consenso = ConsensoFactory.crear(tipoConsenso);


        assertTrue(consenso instanceof ConsensoMayoriaSimple, "El objeto debe ser de tipo ConsensoMayoriaSimple");
    }

    @Test
    @DisplayName("Factory debe crear ConsensoAbsoluto correctamente")
    void testCrearConsensoAbsoluto() {

        String tipoConsenso = "ABSOLUTO";

        Consenso consenso = ConsensoFactory.crear(tipoConsenso);


        assertTrue(consenso instanceof ConsensoAbsoluto, "El objeto debe ser de tipo ConsensoAbsoluto");
    }

    @Test
    @DisplayName("Factory debe crear ConsensoMultiplesMenciones correctamente")
    void testCrearConsensoMultiplesMenciones() {

        String tipoConsenso = "MULTIPLES_MENCIONES";


        Consenso consenso = ConsensoFactory.crear(tipoConsenso);


        assertTrue(consenso instanceof ConsensoMultiplesMenciones, "El objeto debe ser de tipo ConsensoMultiplesMenciones");
    }

    @Test
    @DisplayName("Factory debe devolver ConsensoTrue si el tipo es nulo")
    void testCrearConsensoConNulo() {

        String tipoConsenso = null;


        Consenso consenso = ConsensoFactory.crear(tipoConsenso);


        assertTrue(consenso instanceof ConsensoTrue, "Un tipo nulo debe devolver el ConsensoTrue por defecto");
    }

    @Test
    @DisplayName("Factory debe devolver ConsensoTrue si el tipo no existe")
    void testCrearConsensoConTipoInvalido() {

        String tipoConsenso = "CUALQUIER_COSA";


        Consenso consenso = ConsensoFactory.crear(tipoConsenso);


        assertTrue(consenso instanceof ConsensoTrue, "Un tipo inválido debe devolver el ConsensoTrue por defecto");
    }
}