package modelo.SolicitudEliminacion;

import modelo.Colecciones.Cuenta;
import modelo.Colecciones.Hecho;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class) // Habilita Mockito para toda la clase
class SolicitudEliminacionTest {

    @Mock
    private Cuenta adminMock;
    @Mock
    private Cuenta solicitanteMock;
    @Mock
    private Hecho hechoMock;

    private SolicitudEliminacion solicitudPendiente;

    @BeforeEach
    void setUpGlobal() {
        // Creamos una solicitud real (no spam) que comienza en PENDIENTE
        // Usamos el constructor que define la lógica de spam
        solicitudPendiente = new SolicitudEliminacion(
                "Una descripción normal y válida.",
                LocalDate.now(),
                solicitanteMock,
                hechoMock
        );
    }

    @Nested
    @DisplayName("Pruebas del Método Estático 'esValida'")
    class SolicitudEliminacionValidacionTest {
        // Esta es la clase que vos ya tenías
        @Mock
        private SolicitudEliminacion solicitudMock;
        private List<String> errores;

        @BeforeEach
        void setUp() {
            errores = new ArrayList<>();
        }

        @Test
        @DisplayName("esValida debe devolver false si la solicitud es nula")
        void testEsValidaConSolicitudNula() {
            boolean esValida = SolicitudEliminacion.esValida(null, errores);

            assertFalse(esValida);
            assertEquals(1, errores.size());
            assertEquals("La solicitud no puede ser nula.", errores.get(0));
        }

        @Test
        @DisplayName("esValida debe devolver true si la solicitud no es nula")
        void testEsValidaConSolicitudCorrecta() {
            boolean esValida = SolicitudEliminacion.esValida(solicitudMock, errores);

            assertTrue(esValida);
            assertTrue(errores.isEmpty());
        }
    }

    @Nested
    @DisplayName("Pruebas del Constructor (Detector de Spam)")
    class SolicitudEliminacionSpamTest {

        @Test
        @DisplayName("Constructor debe crear estado PENDIENTE si no es spam")
        void testConstructorNoEsSpam() {

            assertTrue(solicitudPendiente.getEstado() instanceof EstadoPendiente);
            assertNull(solicitudPendiente.getFechaResolucion(), "No debe tener fecha de resolución aún");
            assertNull(solicitudPendiente.getResueltoPor(), "No debe tener admin resolutor aún");
        }

        @Test
        @DisplayName("Constructor debe crear estado RECHAZADO si es spam")
        void testConstructorEsSpam() {

            SolicitudEliminacion solicitudSpam = new SolicitudEliminacion(
                    "esto es una OFERTA increíble, 100% gratis",
                    LocalDate.now(),
                    solicitanteMock,
                    hechoMock
            );

            // Esta aserción ahora debe ser 'true'
            assertTrue(solicitudSpam.getEstado() instanceof EstadoRechazado, "Debería ser Rechazado automáticamente");
            assertNotNull(solicitudSpam.getFechaResolucion(), "Debería tener fecha de resolución automática");
            assertNull(solicitudSpam.getResueltoPor(), "El admin resolutor debe ser nulo (fue automático)");
        }

        @Nested
        @DisplayName("Pruebas del Patrón State (Aceptar/Rechazar)")
        class SolicitudEliminacionEstadoTest {

            @Test
            @DisplayName("Una solicitud PENDIENTE pasa a ACEPTADO al aceptar")
            void testAceptarSolicitudPendiente() {
                // 1. Arrange (Estado inicial)
                assertTrue(solicitudPendiente.getEstado() instanceof EstadoPendiente);

                // 2. Act
                solicitudPendiente.aceptar(adminMock); // El admin acepta

                // 3. Assert (Verificar estado final)
                assertTrue(solicitudPendiente.getEstado() instanceof EstadoAceptado);
                assertNotNull(solicitudPendiente.getFechaResolucion());
                assertEquals(adminMock, solicitudPendiente.getResueltoPor());
            }

            @Test
            @DisplayName("Una solicitud PENDIENTE pasa a RECHAZADO al rechazar")
            void testRechazarSolicitudPendiente() {
                // 1. Arrange
                assertTrue(solicitudPendiente.getEstado() instanceof EstadoPendiente);

                // 2. Act
                solicitudPendiente.rechazar(adminMock); // El admin rechaza

                // 3. Assert
                assertTrue(solicitudPendiente.getEstado() instanceof EstadoRechazado);
                assertNotNull(solicitudPendiente.getFechaResolucion());
                assertEquals(adminMock, solicitudPendiente.getResueltoPor());
            }

            @Test
            @DisplayName("Una solicitud ACEPTADA no cambia de estado al aceptarla de nuevo")
            void testAceptarSolicitudYaAceptada() {
                // 1. Arrange (Forzamos el estado Aceptado)
                solicitudPendiente.aceptar(adminMock);
                Cuenta adminQueResolvio = solicitudPendiente.getResueltoPor();
                LocalDate fechaResolucion = solicitudPendiente.getFechaResolucion();

                assertTrue(solicitudPendiente.getEstado() instanceof EstadoAceptado);

                // 2. Act (Intentamos aceptar de nuevo con otro admin)
                solicitudPendiente.aceptar(null); // Llamamos a la lógica de EstadoAceptado

                // 3. Assert (Nada cambió)
                assertTrue(solicitudPendiente.getEstado() instanceof EstadoAceptado);
                assertEquals(fechaResolucion, solicitudPendiente.getFechaResolucion(), "La fecha no debe cambiar");
                assertEquals(adminQueResolvio, solicitudPendiente.getResueltoPor(), "El admin no debe cambiar");
            }
        }
    }
}