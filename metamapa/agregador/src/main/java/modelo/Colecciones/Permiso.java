package modelo.Colecciones;

import jakarta.persistence.*;

@Entity
@Table(name = "permisos")
public class Permiso {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String nombre;

    public Permiso() {}
    public Permiso(String nombre) { this.nombre = nombre; }

    public String getNombre() { return nombre; }
}