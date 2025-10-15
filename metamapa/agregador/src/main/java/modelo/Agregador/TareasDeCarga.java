package modelo.Agregador;

import modelo.Colecciones.Hecho;
import persistencia.RepositorioHechos;
import java.util.ArrayList;

public class TareasDeCarga {

    public static void ejecutarCargaEstatica() {
        System.out.println("Iniciando tarea de carga desde el servicio estático...");
        ConexionCargadores conexion = new ConexionCargadores();

        // 1. Obtiene los hechos del servicio estático
        ArrayList<Hecho> hechosExternos = conexion.obtenerHechosEstatica();

        // 2. Procesa y guarda los hechos en la base de datos del agregador
        RepositorioHechos repoHechos = RepositorioHechos.getInstancia();
        int hechosNuevos = 0;

        for (Hecho hechoExterno : hechosExternos) {
            // Evita guardar hechos si ya existe uno con el mismo título
            if (!repoHechos.existeHechoConTitulo(hechoExterno.getTitulo())) {
                repoHechos.save(hechoExterno);
                hechosNuevos++;
            }
        }
        System.out.println("Tarea de carga finalizada. Hechos nuevos guardados: " + hechosNuevos + " de " + hechosExternos.size() + " recibidos.");
    }
}