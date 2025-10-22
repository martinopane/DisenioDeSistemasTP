package Persistencia;

import Persistencia.EstadisticaProvincia;
import Modelo.Hecho;
import Modelo.Provincia;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Coleccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String handle;
    @OneToMany(mappedBy = "coleccion")
    private List<EstadisticaProvinciaColeccion> estadisticaProvincias;

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public Coleccion() {

    }

    public Coleccion(String handle) {
        this.handle = handle;
        estadisticaProvincias = new ArrayList<>();
    }

    public Coleccion(String handle, List<EstadisticaProvinciaColeccion> estadisticaProvincias) {
        this.handle = handle;
        this.estadisticaProvincias = estadisticaProvincias;
    }

    public String getHandle() {
        return handle;
    }

    public List<EstadisticaProvinciaColeccion> getEstadisticaProvincias() {
        return estadisticaProvincias;
    }

    public void setHandle(String handle) {
        this.handle = handle;
    }

    public void setEstadisticaProvincias(List<EstadisticaProvinciaColeccion> estadisticaProvincias) {
        this.estadisticaProvincias = estadisticaProvincias;
    }

    public void addEstadisticaProvincia(EstadisticaProvinciaColeccion provincia) {
        estadisticaProvincias.add(provincia);
    }
}
