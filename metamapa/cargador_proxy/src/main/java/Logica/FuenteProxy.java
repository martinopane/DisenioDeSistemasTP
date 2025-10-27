package Logica;

import Modelo.Hecho;

import java.util.ArrayList;

public interface FuenteProxy {

    public ArrayList<Hecho> importarHechos(String link);
}
