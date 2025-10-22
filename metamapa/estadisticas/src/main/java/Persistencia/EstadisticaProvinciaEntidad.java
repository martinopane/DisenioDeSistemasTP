package Persistencia;

import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.OneToOne;

import java.util.Date;

@MappedSuperclass
public class EstadisticaProvinciaEntidad extends EstadisticaEntidad {
    @OneToOne
    private ProvinciaEntidad provinciaEntidad;
    private int cantidad;

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticaProvinciaEntidad() {

    }

    public EstadisticaProvinciaEntidad(Date fecha, ProvinciaEntidad provinciaEntidad, int cantidad) {
        super(fecha);
        this.provinciaEntidad = provinciaEntidad;
        this.cantidad = cantidad;
    }

    public ProvinciaEntidad getProvincia() {
        return provinciaEntidad;
    }

    public void setProvincia(ProvinciaEntidad provinciaEntidad) {
        this.provinciaEntidad = provinciaEntidad;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
