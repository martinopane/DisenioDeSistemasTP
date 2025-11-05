package Modelo;

import jakarta.persistence.*;

import java.util.Date;

@MappedSuperclass
public abstract class EstadisticaProvincia extends Estadistica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Provincia provincia;
    private int cantidad;

    public void calcularEstadistica(Hecho hecho) {
        if(hecho.getProvincia().equals(provincia.getNombre())){
            cantidad++;
        }
    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticaProvincia() {

    }

    public EstadisticaProvincia(Provincia provincia, int cantidad) {
        super();
        this.provincia = provincia;
        this.cantidad = cantidad;
    }

    public Provincia getProvincia() {
        return provincia;
    }

    public void setProvincia(Provincia provincia) {
        this.provincia = provincia;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
