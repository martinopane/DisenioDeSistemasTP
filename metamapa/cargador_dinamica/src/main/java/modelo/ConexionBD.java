package modelo;

import logica.Hecho;

import java.util.Collections;
import java.util.List;

public class ConexionBD implements Repository {



    public List<Hecho> obtenerHechos() {
        return null;
    }

    public List<Hecho> obtenerUltimosHechos() {
        /*int cantidad = Math.min(5, hechos.size());
        return hechos.subList(hechos.size() - cantidad, hechos.size());*/
        return null;
    }


    @Override
    public List<Hecho> getHechos() {
        return obtenerHechos();
    }

    @Override
    public void actualizarHecho(Hecho hecho) {
        /*for (int i = 0; i < hechos.size(); i++) {
            if (hechos.get(i).getTitulo().equals(hecho.getTitulo())) {
                hechos.set(i, hecho);
                return;
            }
        }*/
    }

    @Override
    public List<String> getSolicitudes() {
        return null;
    }



}