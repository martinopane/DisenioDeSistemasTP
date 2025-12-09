package modelo.Colecciones;

import java.util.Set;
import java.util.HashSet;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
@Entity
@Table(name = "categorias")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column (name = "nombre", nullable = false)
    private String nombre;

    @JsonIgnore
    @OneToMany(mappedBy = "categoria")
    private Set<Hecho> hechos = new HashSet<>();

    // Constructor
    public Categoria() {

    }

    public Categoria(String nombreNormalizado) {
        this.nombre = nombreNormalizado;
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
