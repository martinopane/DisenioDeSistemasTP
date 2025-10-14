package modelo.Colecciones;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.Set;
import java.util.HashSet;


@Entity
@Table(name = "ubicaciones")
public class Ubicacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private Double latitud;
    private Double longitud;
    private String pais;
    private String ciudad;
    private String localidad;

    @Transient
    private ExternalUbicacion externalUbicacion;


    @JsonIgnore
    @OneToMany(mappedBy = "ubicacion")
    private Set<Hecho> hechos = new HashSet<>();

    public Ubicacion() {
        this.hechos = new HashSet<>();
    }

    public Ubicacion(Double latitud, Double longitud, String pais, String ciudad, String localidad) {
        this.latitud = latitud;
        this.longitud = longitud;
        this.pais = pais;
        this.ciudad = ciudad;
        this.localidad = localidad;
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

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }


}
