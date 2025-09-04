package modelo;

import java.util.List;

public interface Repository {


    List<Hecho> getHechos();

    void actualizarHecho(Hecho hecho);

    List<String> getSolicitudes();
}