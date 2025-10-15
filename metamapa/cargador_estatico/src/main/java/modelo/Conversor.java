package modelo;

import java.util.ArrayList;
import java.util.HashMap;

public interface Conversor {
     ArrayList<HechoDTO> convertirHechos(String urlArchivo);
}