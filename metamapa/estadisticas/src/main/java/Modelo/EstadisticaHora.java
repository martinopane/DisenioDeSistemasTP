package Modelo;

import jakarta.persistence.*;

import java.util.Date;


@Entity
public class EstadisticaHora extends Estadistica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;
    private int hora;
    private int cantidad;

    public void calcularEstadistica(Hecho hecho) {
        if(hecho.obtenerHora() == hora){
            cantidad++;
        }
    }

    public void generarCSV(){

    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticaHora() {}

    public EstadisticaHora(int hora, int cantidad) {
        super();
        this.hora = hora;
        this.cantidad = cantidad;
    }

    public EstadisticaHora(Date fecha) {
        super(fecha);
        this.hora = 0;
        this.cantidad = 0;
    }

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
