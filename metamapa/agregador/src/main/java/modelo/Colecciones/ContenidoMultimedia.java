package modelo.Colecciones;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;


@Entity
@Table(name = "contenido_multimedia")
public class ContenidoMultimedia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;


    @Column(name = "nombre_archivo")
    private String nombre; // Nuevo campo para guardar el nombre original del archivo

    @Column(name = "tipo_mime")
    private String tipoMime;

    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSubida;

    @Lob
    @Column(name="datos", columnDefinition="LongBlob")
    private byte[] datos; //guardo el archivo en si


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hecho_id", nullable = false)
    @JsonIgnore
    private Hecho hecho;


    public ContenidoMultimedia() {
        this.fechaSubida = new Date();
    }


    public ContenidoMultimedia(String nombre, String tipoMime, byte[] datos, Hecho hecho) {
        this.nombre = nombre;
        this.tipoMime = tipoMime;
        this.datos = datos;
        this.hecho = hecho;
        this.fechaSubida = new Date();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipoMime() {
        return tipoMime;
    }


    public String getNombre() {return nombre;}

    public void setNombre(String nombre) {this.nombre = nombre;}

    public void setTipoMime(String tipoMime) {
        this.tipoMime = tipoMime;
    }

    public Date getFechaSubida() {
        return fechaSubida;
    }

    public void setFechaSubida(Date fechaSubida) {
        this.fechaSubida = fechaSubida;
    }

    public byte[] getDatos() {
        return datos;
    }

    public void setDatos(byte[] datos) {
        this.datos = datos;
    }

    public Hecho getHecho() {
        return hecho;
    }

    public void setHecho(Hecho hecho) {
        this.hecho = hecho;
    }
}
