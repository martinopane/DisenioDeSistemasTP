package Persistencia;

import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.util.Date;

@MappedSuperclass
public class EstadisticaProvinciaEntidad extends EstadisticaEntidad {
    @OneToOne
    private ProvinciaEntidad provinciaEntidad;
    private int cantidad;

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticaProvinciaEntidad() {

    }

    public EstadisticaProvinciaEntidad(ProvinciaEntidad provinciaEntidad, int cantidad) {
        super();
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
