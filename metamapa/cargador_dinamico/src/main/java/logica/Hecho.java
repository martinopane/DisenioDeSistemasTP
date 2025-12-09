package logica;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;

import java.time.LocalDate;
import java.util.*;
import java.util.ArrayList;

import jakarta.persistence.*;
import logica.Fuentes.Fuente;

@Entity
@Table(name = "hechos")
@Inheritance (strategy = InheritanceType.JOINED)
public class Hecho {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name = "titulo")
    private String titulo;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;


    @ManyToOne(fetch = FetchType.EAGER, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;


    @ManyToOne(fetch = FetchType.EAGER, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "ubicacion_id")
    private Ubicacion ubicacion;

    @Column (name = "fecha_hecho")
    @JsonSerialize(using = LocalDateSerializer.class)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fechaHecho;

    @Column (name = "fecha_carga")
    @JsonSerialize(using = LocalDateSerializer.class)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fechaCarga;

    @Enumerated(EnumType.STRING)
    @Column (name = "origen")
    private Origen origen;

    @Column (name = "visible")
    private Boolean visible;

    @Column (name = "anonimo")
    private Boolean anonimo;


    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "fuente_id")
    private Fuente fuente;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private EstadoHecho estado;

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @JoinColumn(name = "contribuyente_id")
    private Contribuyente contribuyente;

    @OneToMany(
            mappedBy = "hecho",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.EAGER
    )
    private List<ContenidoMultimedia> contenidosMultimedia = new ArrayList<>();


    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE }, fetch = FetchType.EAGER)
    @JoinTable(
            name = "hecho_etiqueta",
            joinColumns = { @JoinColumn(name = "hecho_id") },
            inverseJoinColumns = { @JoinColumn(name = "etiqueta_id") }
    )
    private List<Etiqueta> etiquetas = new ArrayList<>();

    public Hecho() {
        this.fechaCarga = LocalDate.now();
        this.visible = true;
        this.anonimo = false;
        this.contenidosMultimedia = new ArrayList<>();
        this.etiquetas = new ArrayList<>();
    }


    public Fuente getFuente() { return fuente; }
    public void setFuente(Fuente fuente) {this.fuente = fuente;}

    public Long getId() { return id;    }
    public void setId(Long id) {this.id = id;}

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    public Ubicacion getUbicacion() { return ubicacion; }
    public void setUbicacion(Ubicacion ubicacion) { this.ubicacion = ubicacion; }
    public LocalDate getFechaHecho() { return fechaHecho; }
    public void setFechaHecho(LocalDate fechaHecho) { this.fechaHecho = fechaHecho; }
    public LocalDate getFechaCarga() { return fechaCarga; }
    public void setFechaCarga(LocalDate fechaCarga) { this.fechaCarga = fechaCarga; }
    public Origen getOrigen() { return origen; }
    public void setOrigen(Origen origen) { this.origen = origen; }
    public Boolean getVisible() { return visible; }
    public void setVisible(Boolean visible) { this.visible = visible; }
    public Boolean getAnonimo() { return anonimo; }
    public void setAnonimo(Boolean anonimo) { this.anonimo = anonimo; }
    public List<ContenidoMultimedia> getContenidosMultimedia() { return contenidosMultimedia; }
    public void setContenidosMultimedia(List<ContenidoMultimedia> contenidosMultimedia) { this.contenidosMultimedia = contenidosMultimedia; }
    public List<Etiqueta> getEtiquetas() { return etiquetas; }
    public void setEtiquetas(List<Etiqueta> etiquetas) { this.etiquetas = etiquetas; }
    public Contribuyente getContribuyente() { return contribuyente; }
    public void setContribuyente(Contribuyente contribuyente) { this.contribuyente = contribuyente; }
    public EstadoHecho getEstado() { return estado; }
    public void setEstado(EstadoHecho estado) { this.estado = estado; }
    public void agregarMultimedia(ContenidoMultimedia contenido) {
        if (this.contenidosMultimedia == null) {
            this.contenidosMultimedia = new ArrayList<>();
        }
        this.contenidosMultimedia.add(contenido);

        contenido.setHecho(this);
    }
}