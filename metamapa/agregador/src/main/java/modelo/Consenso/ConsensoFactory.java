// Archivo: agregador/src/main/java/modelo/Consenso/ConsensoFactory.java
package modelo.Consenso;

public class ConsensoFactory {

    public static Consenso crear(String nombreConsenso) {
        if (nombreConsenso == null || nombreConsenso.isEmpty()) {
            return new ConsensoTrue(); // Default
        }

        switch (nombreConsenso.toUpperCase()) {
            case "ABSOLUTO":
                return new ConsensoAbsoluto();
            case "MAYORIA_SIMPLE":
                return new ConsensoMayoriaSimple();
            case "MULTIPLES_MENCIONES":
                return new ConsensoMultiplesMenciones();
            default:
                // Si no se reconoce, o es TRUE, devuelvo el default
                return new ConsensoTrue();
        }
    }
}