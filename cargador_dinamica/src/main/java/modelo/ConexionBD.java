package modelo;

import java.util.Collections;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class ConexionBD implements Repository {



    public List<Hecho> obtenerHechos() {
        return Collections.unmodifiableList(hechos);
    }

    public List<Hecho> obtenerUltimosHechos() {
        int cantidad = Math.min(5, hechos.size());
        return hechos.subList(hechos.size() - cantidad, hechos.size());
    }


    @Override
    public List<Hecho> getHechos() {
        return obtenerHechos();
    }

    @Override
    public void actualizarHecho(Hecho hecho) {
        for (int i = 0; i < hechos.size(); i++) {
            if (hechos.get(i).getTitulo().equals(hecho.getTitulo())) {
                hechos.set(i, hecho);
                return;
            }
        }
    }

    @Override
    public List<String> getSolicitudes() {
        return Collections.unmodifiableList(solicitudes);
    }



}