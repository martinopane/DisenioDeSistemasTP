
package modelo.Consenso;

public class ConsensoFactory {

    public static Consenso crear(String nombreConsenso) {
        if (nombreConsenso == null || nombreConsenso.isEmpty()) {
            return new ConsensoTrue();
        }

        switch (nombreConsenso.toUpperCase()) {
            case "ABSOLUTO":
                return new ConsensoAbsoluto();
            case "MAYORIA_SIMPLE":
                return new ConsensoMayoriaSimple();
            case "MULTIPLES_MENCIONES":
                return new ConsensoMultiplesMenciones();
            default:

                return new ConsensoTrue();
        }
    }
}