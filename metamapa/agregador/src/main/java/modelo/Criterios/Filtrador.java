package modelo.Criterios;

import modelo.Colecciones.Hecho;

import java.util.*;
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
        Map<Class<? extends CriterioDePertenencia>, List<CriterioDePertenencia>> criteriosPorTipo =
                criterios.stream()
                        .collect(Collectors.groupingBy(CriterioDePertenencia::getClass));


        return hechos.stream()
                .filter(hecho ->
                        criteriosPorTipo.values().stream()
                                .allMatch(listaDelMismoTipo ->
                                        listaDelMismoTipo.stream()
                                                .anyMatch(c -> c.cumpleCriterio(hecho))
                                )
                )
                .collect(Collectors.toList());

        /*if (hechos == null) {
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
                    return true;
                }
                try {

                    return criterio.cumpleCriterio(hecho);
                } catch (Exception e) {

                    System.err.println("ERROR (Filtrador): Aplicando criterio " + criterio.getClass().getSimpleName()
                            + " a hecho ID " + (hecho.getHechos() != null ? hecho.getId() : "N/A")
                            + ": " + e.getMessage());
                    return false;
                }
            });
        }).collect(Collectors.toList());*/
    }

    public boolean cumpleTodosLosCriterios(Hecho hecho, List<CriterioDePertenencia> criterios) {
        if (hecho == null) {
            return false; // Un hecho null no cumple nada
        }
        if (criterios == null || criterios.isEmpty()) {

            return true;
        }

        // Verifica que TODOS los criterios devuelvan true para este hecho
        return criterios.stream().allMatch(criterio -> {
            if (criterio == null) {
                System.err.println("WARN (Filtrador): Se encontró un criterio null al verificar pertenencia.");
                return true; // Ignoramos criterios nulos
            }
            try {

                return criterio.cumpleCriterio(hecho);
            } catch (Exception e) {

                System.err.println("ERROR (Filtrador): Aplicando criterio " + criterio.getClass().getSimpleName()
                        + " al hecho ID " + (hecho.getId() != null ? hecho.getId() : "N/A")
                        + " en cumpleTodosLosCriterios: " + e.getMessage());
                return false;
            }
        });

    }
}
