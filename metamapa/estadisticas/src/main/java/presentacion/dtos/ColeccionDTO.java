package presentacion.dtos;

import Modelo.EstadisticaProvinciaColeccion;

import java.util.List;
import java.util.Map;

public class ColeccionDTO extends ColeccionesDTO{
    private List<EstadisticaProvinciaDTO> estadisticasProvincia;

    public ColeccionDTO(int id, String nombre, String handle, List<EstadisticaProvinciaDTO> estadisticas) {
        super(id, nombre, handle);
        estadisticasProvincia = estadisticas;
    }

    @Override
    public Map<String, Object> toMap() {
        Map<String, Object> map = super.toMap();
        map.put("estadisticasProvincias", estadisticasProvincia.stream().map(EstadisticaProvinciaDTO::toMap).toList());
        return map;
    }
}
