package Persistencia;

import jakarta.persistence.*;

@Entity
@Table(name = "Provincia")
public class ProvinciaEntidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nombre;

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public ProvinciaEntidad() {}

    public ProvinciaEntidad(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
