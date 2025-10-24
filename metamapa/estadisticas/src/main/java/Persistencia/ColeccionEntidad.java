package Persistencia;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Coleccion")
public class ColeccionEntidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String handle;
    @OneToMany(mappedBy = "coleccion")
    private List<EstadisticaProvinciaEntidadColeccion> estadisticaProvincias;

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public ColeccionEntidad() {

    }

    public ColeccionEntidad(String handle) {
        this.handle = handle;
        estadisticaProvincias = new ArrayList<>();
    }

    public ColeccionEntidad(String handle, List<EstadisticaProvinciaEntidadColeccion> estadisticaProvincias) {
        this.handle = handle;
        this.estadisticaProvincias = estadisticaProvincias;
    }

    public String getHandle() {
        return handle;
    }

    public List<EstadisticaProvinciaEntidadColeccion> getEstadisticaProvincias() {
        return estadisticaProvincias;
    }

    public void setHandle(String handle) {
        this.handle = handle;
    }

    public void setEstadisticaProvincias(List<EstadisticaProvinciaEntidadColeccion> estadisticaProvincias) {
        this.estadisticaProvincias = estadisticaProvincias;
    }

    public void addEstadisticaProvincia(EstadisticaProvinciaEntidadColeccion provincia) {
        estadisticaProvincias.add(provincia);
    }
}
