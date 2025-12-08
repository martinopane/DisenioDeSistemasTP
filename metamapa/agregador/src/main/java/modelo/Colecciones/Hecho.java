package modelo.Colecciones;
import com.fasterxml.jackson.annotation.JsonIgnore; // Importante
import org.hibernate.Hibernate;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import modelo.Colecciones.Fuentes.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.ArrayList;
import java.util.stream.Collectors;
import jakarta.persistence.*;

@Entity
@Table(name = "hechos")
@Inheritance (strategy = InheritanceType.JOINED)
public class Hecho {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "titulo")
    private String titulo;


    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.MERGE)
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.MERGE)
    @JoinColumn(name = "ubicacion_id")
    private Ubicacion ubicacion;

    @Column(name = "fecha_hecho")
    @JsonSerialize(using = LocalDateSerializer.class)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fechaHecho;


    @Column(name = "fecha_carga")
    @JsonSerialize(using = LocalDateSerializer.class)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fechaCarga;


    @Enumerated(EnumType.STRING)
    @Column(name = "origen")
    private Origen origen;


    @Column(name = "anonimo")
    private Boolean anonimo;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private EstadoHecho estado;

    @Column(name = "visible")
    private Boolean visible;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "fuente_id")
    private Fuente fuente;


    @OneToMany(
            mappedBy = "hecho",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.EAGER
    )
    private List<ContenidoMultimedia> contenidosMultimedia = new ArrayList<>();

    @Column(name = "comentario_revision", columnDefinition = "TEXT")
    private String comentarioRevision;


    @JsonIgnore
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
    @JoinTable(
            name = "hecho_contenido",
            joinColumns = {@JoinColumn(name = "hecho_id")},
            inverseJoinColumns = {@JoinColumn(name = "contenido_id")}
    )
    private List<ContenidoMultimedia> multimedias = new ArrayList<>();//TODO: esto nunca se usa

    @JsonIgnore
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.EAGER)
    @JoinTable(
            name = "hecho_coleccion",
            joinColumns = {@JoinColumn(name = "hecho_id")},
            inverseJoinColumns = {@JoinColumn(name = "coleccion_id")}
    )
    private List<Coleccion> colecciones = new ArrayList<>();

    @JsonIgnore
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
    @JoinTable(
            name = "hecho_etiqueta",
            joinColumns = {@JoinColumn(name = "hecho_id")},
            inverseJoinColumns = {@JoinColumn(name = "etiqueta_id")}
    )
    private List<Etiqueta> etiquetas = new ArrayList<>();

    @JsonIgnore
    @ManyToMany(mappedBy = "hechosConsensuados", fetch = FetchType.LAZY)
    private List<Coleccion> coleccionesConsensuadas = new ArrayList<>();

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @JoinColumn(name = "contribuyente_id")
    private Contribuyente contribuyente;


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Hecho hecho = (Hecho) o;
        return Objects.equals(id, hecho.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    public String getTitulo() {
        return titulo;
    }   



    public Hecho() {
        this.fechaCarga = LocalDate.now();
        this.anonimo = false;
        this.contenidosMultimedia = new ArrayList<>();
        this.etiquetas = new ArrayList<>();
    }

    public Hecho(String titulo, String descripcion, LocalDate fechaHecho, Ubicacion ubicacion, Categoria categoria, Origen origen) {
        this();
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fechaHecho = fechaHecho;
        this.ubicacion = ubicacion;
        this.categoria = categoria;
        this.origen = origen;


        /*
        if (this.ubicacion != null) {
            this.ubicacion.agregarHecho(this);
        }
        if (this.categoria != null) {
            this.categoria.getHechos().add(this);
        }

         */
    }


    public List<ContenidoMultimedia> getContenidosMultimedia() {
        return contenidosMultimedia;
    }

    public void setContenidosMultimedia(List<ContenidoMultimedia> contenidosMultimedia) {
        this.contenidosMultimedia = contenidosMultimedia;
    }



    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

    public LocalDate getFechaHecho() {
        return fechaHecho;
    }

    public void setFechaHecho(LocalDate fechaHecho) {
        this.fechaHecho = fechaHecho;
    }

    public LocalDate getFechaCarga() {
        return fechaCarga;
    }

    public void setFechaCarga(LocalDate fechaCarga) {
        this.fechaCarga = fechaCarga;
    }

    public Origen getOrigen() {
        return origen;
    }

    public void setOrigen(Origen origen) {
        this.origen = origen;
    }




    @JsonIgnore
    public List<Coleccion> getColecciones() {
        return colecciones;
    }

    public void setColecciones(List<Coleccion> colecciones) {
        this.colecciones = colecciones;
    }

    public Boolean getAnonimo() {
        return anonimo;
    }

    public void setAnonimo(Boolean anonimo) {
        this.anonimo = anonimo;
    }

    public List<ContenidoMultimedia> getMultimedias() {
        return contenidosMultimedia;
    }

    public void setMultimedias(ArrayList<ContenidoMultimedia> multimedias) {
        this.contenidosMultimedia = multimedias;
    }

    public List<Etiqueta> getEtiquetas() {
        return etiquetas;
    }

    public void setEtiquetas(List<Etiqueta> etiquetas) {
        this.etiquetas = etiquetas;
    }

    public void agregarEtiqueta(Etiqueta etiqueta) {
        etiquetas.add(etiqueta);
    }

    public Fuente getFuente() {
        return fuente;
    }

    public void setFuente(Fuente fuente) {
        this.fuente = fuente;
    }

    public boolean mismoTitulo(Hecho h){
        return titulo.equals(h.getTitulo());
    }

    //hacer el getHechos
    public List<Hecho> getHechos() {
        return new ArrayList<>();
    }

    public Long getId() { return id;    }

    public void setId(Long id) {this.id = id;}

    public void agregarMultimedia(ContenidoMultimedia contenido) {
        if (this.contenidosMultimedia == null) {
            this.contenidosMultimedia = new ArrayList<>();
        }
        this.contenidosMultimedia.add(contenido);
        contenido.setHecho(this);
    }
    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("id", this.id);
        map.put("titulo", this.titulo);
        map.put("descripcion", this.descripcion);
        map.put("fechaHecho", this.fechaHecho);
        map.put("fechaCarga", this.fechaCarga);

        if(this.categoria != null) {
            map.put("categoria", this.categoria.getNombre());
        }

        if(this.ubicacion != null) {
            map.put("ubicacion", Map.of(
                    "latitud", this.ubicacion.getLatitud(),
                    "longitud", this.ubicacion.getLongitud()
            ));
        }

        // --- FIX CRÍTICO: Solo leer colecciones si Hibernate ya las cargó ---
        // Si intentamos leer 'this.colecciones' y no está inicializada, explota.
        if(this.colecciones != null && Hibernate.isInitialized(this.colecciones)) {
            List<String> handles = colecciones.stream()
                    .map(Coleccion::getHandler)
                    .collect(Collectors.toList());
            map.put("colecciones", handles);
        }
        // -------------------------------------------------------------------

        return map;
    }
    public Contribuyente getContribuyente() {
        return contribuyente;
    }

    public void setContribuyente(Contribuyente contribuyente) {
        this.contribuyente = contribuyente;
    }

    public void setVisible(Boolean visible) {
        this.visible = visible;
    }

    public Boolean getVisible() {
        return visible;
    }

    public boolean esEditable() {
        if (this.fechaCarga == null) return true; // Si no tiene fecha, asumimos editable
        long diasDiferencia = ChronoUnit.DAYS.between(this.fechaCarga, LocalDate.now());
        return diasDiferencia <= 7;
    }

    public EstadoHecho getEstado() {
        return estado;
    }

    public void setEstado(EstadoHecho estado) {
        this.estado = estado;
    }

    public String getComentarioRevision() {
        return comentarioRevision;
    }

    public void setComentarioRevision(String comentarioRevision) {
        this.comentarioRevision = comentarioRevision;
    }
}
