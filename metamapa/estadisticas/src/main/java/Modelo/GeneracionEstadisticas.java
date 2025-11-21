package Modelo;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "generacionEstadisticas")
public class GeneracionEstadisticas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @OneToMany(mappedBy = "reporte")
    private List<Estadistica> estadisticas = new ArrayList<>();
    @Column(name = "fechaGeneracion")
    private LocalDate fechaGeneracion;

    public GeneracionEstadisticas(List<Estadistica> estadisticas, LocalDate fecha) {
        this.estadisticas = estadisticas;
        this.fechaGeneracion = fecha;
    }

    public GeneracionEstadisticas() {

    }

    public List<Estadistica> getEstadisticas() {
        return estadisticas;
    }

    public void setEstadisticas(List<Estadistica> estadisticas) {
        this.estadisticas = estadisticas;
    }

    public LocalDate getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(LocalDate fecha) {
        this.fechaGeneracion = fecha;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
