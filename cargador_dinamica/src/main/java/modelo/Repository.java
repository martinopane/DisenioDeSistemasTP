package modelo;

import java.util.List;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public interface Repository {


    List<Hecho> getHechos();

    void actualizarHecho(Hecho hecho);

    List<String> getSolicitudes();
}