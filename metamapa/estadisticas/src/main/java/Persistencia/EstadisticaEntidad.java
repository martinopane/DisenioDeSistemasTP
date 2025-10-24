package Persistencia;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "Entidad")
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class EstadisticaEntidad {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    private long id;
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticaEntidad(){}

    public EstadisticaEntidad(Date fecha) {
        this.fecha = fecha;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
}

