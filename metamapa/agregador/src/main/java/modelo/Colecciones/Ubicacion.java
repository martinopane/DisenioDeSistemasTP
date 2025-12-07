package modelo.Colecciones;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.util.Set;
import java.util.HashSet;


@Entity
@Table(name = "ubicaciones")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Ubicacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ubicacion")
    private Long id;

    @Column(name = "latitud")
    private Double latitud;

    @Column(name = "longitud")
    private Double longitud;


    @Column(name = "pais")
    private String pais;

    @Column(name = "provincia")
    private String provincia;

    @Column(name = "localidad")
    private String localidad;
    @Transient
    private ExternalUbicacion externalUbicacion;


    @JsonIgnore
    @OneToMany(mappedBy = "ubicacion")
    private Set<Hecho> hechos = new HashSet<>();

    public Ubicacion() {
        this.hechos = new HashSet<>();
    }

    public Ubicacion(Double latitud, Double longitud) {
        this.latitud = latitud;
        this.longitud = longitud;
    }

    public Ubicacion(Double latitud, Double longitud, String pais, String provincia, String localidad) {
        this.latitud = latitud;
        this.longitud = longitud;
        this.pais = pais;
        this.provincia = provincia;
        this.localidad = localidad;
        this.hechos = new HashSet<>();
    }


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Double getLatitud() {
        return latitud;
    }
    public void setLatitud(Double latitud) {
        this.latitud = latitud;
    }
    public Double getLongitud() {
        return longitud;
    }
    public void setLongitud(Double longitud) {
        this.longitud = longitud;
    }

    public String getPais() {
        return pais;
    }
    public void setPais(String pais) {
        this.pais = pais;
    }
    public String getProvincia() {
        return provincia;
    }
    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }
    public String getLocalidad() {
        return localidad;
    }
    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public void agregarHecho(Hecho hecho) {
        if (this.hechos == null) {
            this.hechos = new HashSet<>();
        }
        this.hechos.add(hecho);

        if (hecho.getUbicacion() != this) {
            hecho.setUbicacion(this);
        }
         }

    @Transient
    public String getCoordenadasKey() {
               return this.latitud + "," + this.longitud;
     }
    }




