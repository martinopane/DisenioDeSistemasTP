package modelo;

import persistencia.HechoDTO;

import java.util.ArrayList;

public interface Conversor {
     ArrayList<HechoDTO> convertirHechos(String urlArchivo);
}