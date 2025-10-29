package modelo.Colecciones;

import java.util.Set;
import java.util.HashSet;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
@Entity
@Table(name = "categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column (name = "nombre")
    private String nombre;

    @JsonIgnore
    @OneToMany(mappedBy = "categoria")
    private Set<Hecho> hechos = new HashSet<>();

    // Constructor
    public Categoria() {
        this.hechos = new HashSet<>();
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public Categoria(String nombre) {
        this(); // Llama al constructor vacío para inicializar el Set
        this.nombre = nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Set<Hecho> getHechos() {
        return hechos;
    }

    public void setHechos(Set<Hecho> hechos) {
        this.hechos = hechos;
    }



}
