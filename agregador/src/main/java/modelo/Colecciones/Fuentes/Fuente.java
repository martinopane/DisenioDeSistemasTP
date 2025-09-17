package modelo.Colecciones.Fuentes;

import modelo.Colecciones.Hecho;
import java.util.Set;
import java.util.HashSet;
import jakarta.persistence.*;
import java.util.ArrayList;

@Entity
@Table(name = "fuentes")
@Inheritance(strategy = InheritanceType.JOINED)
public  class Fuente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "fuente")
    private Set<Hecho> hechos = new HashSet<>();


    private TipoFuente tipo;

    // Constructor sin argumentos requerido por JPA
    public Fuente() {
        this.hechos = new HashSet<>();
    }


    public Fuente(Long id, TipoFuente tipo) {
        this.id = id;
        this.tipo = tipo;
        this.hechos = new HashSet<>();
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }


    public TipoFuente getTipo() {
        return tipo;
    }

    public void setTipo(TipoFuente tipo) {
        this.tipo = tipo;
    }

    public Set<Hecho> getHechos() {
        return hechos;
    }

    public void setHechos(Set<Hecho> hechos) {
        this.hechos = hechos;
    }

}


