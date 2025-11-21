package presentacion.dtos;

import Modelo.EstadisticaProvinciaColeccion;

import java.util.List;
import java.util.Map;

public class ColeccionDTO extends ColeccionesDTO{
    private List<EstadisticaProvinciaColeccion> estadisticasProvincia;

    public ColeccionDTO(int id, String nombre, String handle, List<EstadisticaProvinciaColeccion> estadisticas) {
        super(id, nombre, handle);
        estadisticasProvincia = estadisticas;
    }

    @Override
    public Map<String, Object> toMap() {
        Map<String, Object> map = super.toMap();
        map.put("estadisticasProvincia", estadisticasProvincia.stream().map(EstadisticaProvinciaColeccion::toMap).toList());
        return map;
    }
}
