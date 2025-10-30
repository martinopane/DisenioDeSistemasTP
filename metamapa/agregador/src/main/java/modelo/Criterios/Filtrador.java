package modelo.Criterios;

import modelo.Colecciones.Hecho;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Filtrador {
    private static Filtrador instancia;

    private Filtrador() {

    }


    public static Filtrador getInstancia() {
        if (instancia == null) {
            instancia = new Filtrador();
        }
        return instancia;
    }

    public List<Hecho> filtrarHechos(List<Hecho> hechos, List<CriterioDePertenencia> criterios) {


        if (hechos == null) {
            System.err.println("WARN (Filtrador): La lista de hechos de entrada era null.");
            return new ArrayList<>();
        }


        if (criterios == null || criterios.isEmpty()) {
            return new ArrayList<>(hechos); // Crea una copia segura
        }

        // 3. Filtrado con Streams
        return hechos.stream().filter(hecho -> {
            if (hecho == null) return false;

            return criterios.stream().allMatch(criterio -> {
                if (criterio == null) {
                    System.err.println("WARN (Filtrador): Se encontró un criterio null en la lista.");
                    return true; // Ignorar criterios nulos (considerar true para no filtrar por error)
                }
                try {
                    // Llamar al método específico de cada criterio
                    return criterio.cumpleCriterio(hecho);
                } catch (Exception e) {
                    // Loguear el error si un criterio falla durante la evaluación
                    System.err.println("ERROR (Filtrador): Aplicando criterio " + criterio.getClass().getSimpleName()
                            + " a hecho ID " + (hecho.getHechos() != null ? hecho.getId() : "N/A")
                            + ": " + e.getMessage());
                    return false; // Si un criterio falla, el hecho no cumple
                }
            });
        }).collect(Collectors.toList());
    }

    public boolean cumpleTodosLosCriterios(Hecho hecho, List<CriterioDePertenencia> criterios) {
        if (hecho == null) {
            return false; // Un hecho null no cumple nada
        }
        if (criterios == null || criterios.isEmpty()) {
            // Si no hay criterios definidos (ej. en la colección),
            // se considera que el hecho pertenece por defecto.
            return true;
        }

        // Verifica que TODOS los criterios devuelvan true para este hecho
        return criterios.stream().allMatch(criterio -> {
            if (criterio == null) {
                System.err.println("WARN (Filtrador): Se encontró un criterio null al verificar pertenencia.");
                return true; // Ignoramos criterios nulos
            }
            try {
                // Llama al método de cada criterio específico
                return criterio.cumpleCriterio(hecho);
            } catch (Exception e) {
                // Loguear error si un criterio falla durante la evaluación
                System.err.println("ERROR (Filtrador): Aplicando criterio " + criterio.getClass().getSimpleName()
                        + " al hecho ID " + (hecho.getId() != null ? hecho.getId() : "N/A")
                        + " en cumpleTodosLosCriterios: " + e.getMessage());
                return false; // Si un criterio falla, el hecho no cumple
            }
        });

    }
}
