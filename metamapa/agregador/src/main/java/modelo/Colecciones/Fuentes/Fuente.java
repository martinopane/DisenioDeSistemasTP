package modelo.Colecciones.Fuentes;

import com.fasterxml.jackson.annotation.JsonIgnore;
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

    @JsonIgnore
    @OneToMany(mappedBy = "fuente")
    private Set<Hecho> hechos = new HashSet<>();

    @JsonIgnore
    @Column(unique = true)
    private String url;

    private Boolean reprocesar;

    @Enumerated(EnumType.STRING)
    //@Column(unique = true) //me vigila  que no se cree mas de una fila con el mismo tipo de fuente
    private TipoFuente tipoFuente;

    // Constructor sin argumentos requerido por JPA
    public Fuente() {
        this.hechos = new HashSet<>();
    }


    public Fuente(Long id, TipoFuente tipo) {
        this.id = id;
        this.tipoFuente = tipo;
        this.hechos = new HashSet<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public TipoFuente getTipo() {
        return tipoFuente;
    }


    public void setTipo(TipoFuente tipo) {
        this.tipoFuente = tipo;
    }

    public Set<Hecho> getHechos() {
        return hechos;
    }

    public void setHechos(Set<Hecho> hechos) {
        this.hechos = hechos;
    }


    public void setId(int id) {
        this.id = (long) id;
    }

    public TipoFuente getTipoFuente() {
        return tipoFuente;
    }


    public void setTipoFuente(TipoFuente tipoFuente) {
        this.tipoFuente = tipoFuente;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Boolean getReprocesar() {
        return reprocesar;
    }

    public void setReprocesar(Boolean reprocesar) {
        this.reprocesar = reprocesar;
    }

    public boolean mismoHecho(Hecho hecho) {
        if (this.hechos == null || hecho == null) {
            return false;
        }


        return this.hechos.stream().anyMatch(h ->
                h.getTitulo().equals(hecho.getTitulo()) &&
                        h.getFechaHecho().equals(hecho.getFechaHecho())
        );


    }
}


