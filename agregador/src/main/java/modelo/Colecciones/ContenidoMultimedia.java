package modelo.Colecciones;

import java.util.Date;
import java.util.UUID;

public class ContenidoMultimedia {
    private UUID uuid;
    private String tipoMime;
    private Date fechaSubida;

    public ContenidoMultimedia(UUID uuid, String tipoMime, Date fechaSubida) {
        this.uuid = uuid;
        this.tipoMime = tipoMime;
        this.fechaSubida = fechaSubida;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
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
}
