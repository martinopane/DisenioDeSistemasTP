package modelo.Colecciones;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import modelo.Colecciones.Fuentes.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.ArrayList;
import org.hibernate.LazyInitializationException;
import jakarta.persistence.*;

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

        @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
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


    @Column (name = "anonimo")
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
    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE }, fetch = FetchType.LAZY)
    @JoinTable(
            name = "hecho_contenido",
            joinColumns = { @JoinColumn(name = "hecho_id") },
            inverseJoinColumns = { @JoinColumn(name = "contenido_id") }
    )
    private List<ContenidoMultimedia> multimedias = new ArrayList<>();//TODO: esto nunca se usa

    @JsonIgnore
    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE }, fetch = FetchType.LAZY)
    @JoinTable(
            name = "hecho_coleccion",
            joinColumns = { @JoinColumn(name = "hecho_id") },
            inverseJoinColumns = { @JoinColumn(name = "coleccion_id") }
    )
    private List<Coleccion> colecciones = new ArrayList<>();

    @JsonIgnore
    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE }, fetch = FetchType.LAZY)
    @JoinTable(
            name = "hecho_etiqueta",
            joinColumns = { @JoinColumn(name = "hecho_id") },
            inverseJoinColumns = { @JoinColumn(name = "etiqueta_id") }
    )
    private List<Etiqueta> etiquetas = new ArrayList<>();

    @JsonIgnore
    @ManyToMany(mappedBy = "hechosConsensuados", fetch = FetchType.LAZY)
    private List<Coleccion> coleccionesConsensuadas = new ArrayList<>();

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @JoinColumn(name = "contribuyente_id")
    private Contribuyente contribuyente;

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
        map.put("origen", this.origen);
        map.put("anonimo", this.anonimo);
        map.put("visible", this.visible);
        map.put("estado", this.getEstado() != null ? this.getEstado().toString() : null);
        map.put("comentarioRevision", this.getComentarioRevision());


        String textoAutor;
        if (Boolean.TRUE.equals(this.anonimo)) {
            textoAutor = "Anónimo";
        } else if (this.contribuyente != null) {
            textoAutor = this.contribuyente.getNombre() + " " + this.contribuyente.getApellido();

            Map<String, Object> cData = new HashMap<>();
            cData.put("id", this.contribuyente.getId());
            cData.put("nombre", this.contribuyente.getNombre());
            cData.put("edad", this.contribuyente.calcularEdad());

            map.put("contribuyente", cData);
        } else {

            textoAutor = "@" + (this.origen != null ? this.origen.toString() : "Desconocido");
        }
        map.put("autor", textoAutor);


        if (this.fuente != null) {
            Map<String, Object> fMap = new HashMap<>();
            fMap.put("id", this.fuente.getId());
            fMap.put("tipoFuente", this.fuente.getTipoFuente());
            fMap.put("nombre", this.fuente.getTipoFuente() != null ? this.fuente.getTipoFuente().toString() : "Externa");
            map.put("fuente", fMap);
        }


        if (this.categoria != null) {
            Map<String, Object> catMap = new HashMap<>();
            catMap.put("id", this.categoria.getId());
            catMap.put("nombre", this.categoria.getNombre());
            map.put("categoria", catMap);
        }


        if (this.ubicacion != null) {
            Map<String, Object> ubiMap = new HashMap<>();
            ubiMap.put("latitud", this.ubicacion.getLatitud());
            ubiMap.put("longitud", this.ubicacion.getLongitud());
            ubiMap.put("provincia", this.ubicacion.getProvincia());
            ubiMap.put("localidad", this.ubicacion.getLocalidad());
            map.put("ubicacion", ubiMap);
        }


        List<Map<String, Object>> multimediaList = new ArrayList<>();
        if (this.contenidosMultimedia != null) {
            for (ContenidoMultimedia cm : this.contenidosMultimedia) {
                Map<String, Object> mediaMap = new HashMap<>();
                mediaMap.put("id", cm.getId());

                multimediaList.add(mediaMap);
            }
        }
        map.put("contenidosMultimedia", multimediaList);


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

    public List<Coleccion> getColecciones() {
        if (this.colecciones == null) {
            this.colecciones = new ArrayList<>();
        }
        return colecciones;
    }

    public void setColecciones(List<Coleccion> colecciones) {
        this.colecciones = colecciones;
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

    public String getAutor() {
        if (Boolean.TRUE.equals(this.anonimo)) {
            return "Anónimo";
        } else if (this.contribuyente != null) {
            return this.contribuyente.getNombre() + " " + this.contribuyente.getApellido();
        } else {
            return "@" + (this.origen != null ? this.origen.toString() : "Desconocido");
        }
    }
}
