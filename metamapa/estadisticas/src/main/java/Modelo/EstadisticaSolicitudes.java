package Modelo;

import Persistencia.Repositorios.RepositorioEstadisticasSolicitudes;
import jakarta.persistence.*;

import java.util.List;
import java.util.Map;

@Entity
@Table(name = "estadisticaSolicitudes")
public class EstadisticaSolicitudes extends Estadistica {
    @Column(name = "solicitudesTotales")
    private int solicitudesTotales;
    @Column(name = "solicitudesSpam")
    private int solicitudesSpam;

    @Override
    public void calcularEstadistica(Hecho hecho) {
        List<Solicitud> solicitudes = hecho.getSolicitudes();
        solicitudesTotales += solicitudes.size();
        solicitudesSpam += (int) solicitudes.stream().filter(Solicitud::isEsSpam).count();
    }

    public Map<String, Object> toMap() {
        Map<String, Object> map = super.toMap();

        map.put("solicitudesTotales", solicitudesTotales);
        map.put("solicitudesSpam", solicitudesSpam);

        return map;
    }

    public void persistirse() {
        RepositorioEstadisticasSolicitudes.get().insert(this);
    }

    public int getSolicitudesTotales() {
        return solicitudesTotales;
    }

    public void setSolicitudesTotales(int solicitudesTotales) {
        this.solicitudesTotales = solicitudesTotales;
    }

    public int getSolicitudesSpam() {
        return solicitudesSpam;
    }

    public void setSolicitudesSpam(int solicitudesSpam) {
        this.solicitudesSpam = solicitudesSpam;
    }


}
