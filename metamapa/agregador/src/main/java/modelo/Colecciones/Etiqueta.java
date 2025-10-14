package modelo.Colecciones;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "etiquetas")
public class Etiqueta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="nombreEtiqueta")
    private String nombreEtiqueta;

    // 2. AGREGAR ESTA ANOTACIÓN PARA ROMPER EL BUCLE
    @JsonIgnore
    @ManyToMany(mappedBy = "etiquetas")
    private List<Hecho> hechos = new ArrayList<>();

    public Etiqueta() {}

    public Etiqueta(String nombreEtiqueta) {
        this.nombreEtiqueta = nombreEtiqueta;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreEtiqueta() {
        return nombreEtiqueta;
    }

    public void setNombreEtiqueta(String nombreEtiqueta) {
        this.nombreEtiqueta = nombreEtiqueta;
    }
}
