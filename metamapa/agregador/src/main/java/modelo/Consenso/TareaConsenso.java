package modelo.Consenso;

import modelo.Colecciones.Coleccion;
import persistencia.RepositorioColecciones;

import java.util.List;
import java.util.TimerTask;

public class TareaConsenso extends TimerTask {

    @Override
    public void run() {
        List<Coleccion> colecciones = RepositorioColecciones.get().getColecciones();
        for (Coleccion coleccion : colecciones) {
            coleccion.tareaConsenso();
        }
    }
}
