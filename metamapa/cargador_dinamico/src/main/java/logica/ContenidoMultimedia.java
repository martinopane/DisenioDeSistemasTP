package logica;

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
    private String nombre;

    @Column(name = "tipo_mime")
    private String tipoMime;

    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSubida;

    @Lob
    @Column(name="datos", columnDefinition="LongBlob")
    @JsonIgnore
    private byte[] datos;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hecho_id", nullable = false)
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


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTipoMime() { return tipoMime; }
    public void setTipoMime(String tipoMime) { this.tipoMime = tipoMime; }
    public Date getFechaSubida() { return fechaSubida; }
    public void setFechaSubida(Date fechaSubida) { this.fechaSubida = fechaSubida; }
    public byte[] getDatos() { return datos; }
    public void setDatos(byte[] datos) { this.datos = datos; }
    public Hecho getHecho() { return hecho; }
    public void setHecho(Hecho hecho) { this.hecho = hecho; }



    public String getUrl() {
        if (this.getId() != null) {

            String baseUrl = System.getenv("CARGADOR_DINAMICO_EXTERNA_URL");

            if (baseUrl == null || baseUrl.isEmpty()) {

                baseUrl = "http://localhost:8083";
            }

            if(baseUrl.endsWith("/")) {
                baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
            }

            return baseUrl + "/api/multimedia/" + this.getId();
        }
        return null;
    }


}