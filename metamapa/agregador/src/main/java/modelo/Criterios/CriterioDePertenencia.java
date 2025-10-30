package modelo.Criterios;

import jakarta.persistence.*;
import modelo.Colecciones.Hecho;

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class CriterioDePertenencia {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    public abstract boolean cumpleCriterio(Hecho hecho);
}
