package Modelo;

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

    public void calcularEstadistica(Hecho hecho){

    }

    public void generarCSV(){

    }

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
