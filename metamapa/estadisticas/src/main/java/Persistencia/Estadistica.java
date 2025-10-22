package Persistencia;

import Modelo.Hecho;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class Estadistica {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    private long id;
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public Estadistica(){}

    public Estadistica(Date fecha) {
        this.fecha = fecha;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
}

