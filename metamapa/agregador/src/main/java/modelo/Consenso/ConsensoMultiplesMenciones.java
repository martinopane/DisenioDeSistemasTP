package modelo.Consenso;

import modelo.Colecciones.Hecho;
import modelo.Colecciones.Fuentes.Fuente;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class ConsensoMultiplesMenciones implements Consenso{

    @Override
    public boolean consensuado(Hecho hecho, List<Fuente> fuentes) {
        int apariciones = 0;
        for (Fuente fuente : fuentes){
            Set<Hecho> hechos = fuente.getHechos();

            if(hechos.contains(hecho)){
                apariciones++;
            }

            for (Hecho h : hechos){
                if(h.mismoTitulo(hecho) && !Objects.equals(h, hecho)){
                    return false;
                }
            }
        }
        return apariciones >= 2;
    }
}