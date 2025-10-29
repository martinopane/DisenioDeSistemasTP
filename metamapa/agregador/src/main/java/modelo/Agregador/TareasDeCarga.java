package modelo.Agregador;


import modelo.Colecciones.Hecho;
import java.util.ArrayList;

public class TareasDeCarga {

    public static void ejecutarCargaEstatica() {
        System.out.println("Iniciando tarea de carga desde el servicio estático...");

        try {
            // 1. Obtenemos la instancia ÚNICA del Agregador.
            // Esta instancia ya tiene los repos, normalizadores y la lógica de guardado.
            Agregador agregador = Agregador.getInstancia();

            // 2. Obtenemos la conexión (esto se mantiene igual)
            ConexionCargadores conexion = new ConexionCargadores();

            // 3. Obtiene los hechos del servicio estático
            ArrayList<Hecho> hechosExternos = conexion.obtenerHechosEstatica();

            // 4. Se elimina toda la creación de Repos, Normalizadores y manejo de Transacciones.

            int hechosProcesados = 0;
            for (Hecho hechoExterno : hechosExternos) {

                // 5. Delegamos TODA la lógica al Agregador.
                // El métoodo agregarHecho() se encargará de:
                //   - Comprobar duplicados
                //   - Normalizar (Categoría, Ubicación, Fecha)
                //   - Guardar en la BBDD (manejando su propia transacción)
                agregador.agregarHecho(hechoExterno);
                hechosProcesados++;
            }

            System.out.println("Tarea de carga finalizada. Hechos procesados: " + hechosProcesados + " de " + hechosExternos.size() + " recibidos.");

        } catch (Exception e) {
            System.err.println("Error en la carga estática: " + e.getMessage());
            e.printStackTrace();
            // Ya no manejamos rollback, el métoodo save() del repositorio lo hace si falla.
        }
        // Ya no hay 'finally' para cerrar el 'em'.
    }
}


