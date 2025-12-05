package Modelo;

import jakarta.persistence.*;

import java.util.HashMap;
import java.util.Map;


@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class Estadistica {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    @ManyToOne
    @JoinColumn(name = "generacion_estadisticas_id")
    private GeneracionEstadisticas reporte;

    public void calcularEstadistica(Hecho hecho){}

    public void persistirse(EntityManager em) {

    }

    public Map<String, Object> toMap(){
        Map<String, Object> map = new HashMap<>();

        map.put("fechaCreacion", reporte.getFechaGeneracion());

        return map;
    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public Estadistica(){}

    public GeneracionEstadisticas getReporte() {
        return reporte;
    }

    public void setReporte(GeneracionEstadisticas reporte) {
        this.reporte = reporte;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
