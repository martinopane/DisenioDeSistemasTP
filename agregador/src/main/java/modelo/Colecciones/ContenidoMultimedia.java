package modelo.Colecciones;

import java.util.Date;
import java.util.UUID;

import jakarta.persistence.*;


@Entity
@Table(name = "contenido_multimedia")
public class ContenidoMultimedia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    @Column(name = "tipo_mime")
    private String tipoMime;

    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSubida;

    @Lob
    @Column(name="datos", columnDefinition="LongBlob")
    private byte[] datos; //guardo el archivo en si


    public ContenidoMultimedia() {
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
}
