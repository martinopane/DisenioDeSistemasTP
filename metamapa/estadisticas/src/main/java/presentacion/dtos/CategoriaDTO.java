package presentacion.dtos;

import Modelo.*;

import java.util.List;
import java.util.Map;

public class CategoriaDTO extends CategoriasDTO {
    private List<EstadisticaProvinciaDTO> estadisticasProvincias;
    private List<EstadisticaHoraDTO> estadisticasHoras;

    public CategoriaDTO(String nombre, int id, int hechosTotales, List<EstadisticaProvinciaDTO> estadisticasProvincias, List<EstadisticaHoraDTO> estadisticasHoras) {
        super(nombre, id, hechosTotales);
        this.estadisticasProvincias = estadisticasProvincias;
        this.estadisticasHoras = estadisticasHoras;
    }

    @Override
    public Map<String, Object> toMap() {
        Map<String, Object> map = super.toMap();
        map.put("estadisticasProvincias", estadisticasProvincias.stream().map(EstadisticaProvinciaDTO::toMap).toList());
        map.put("estadisticasHoras", estadisticasHoras.stream().map(EstadisticaHoraDTO::toMap).toList());
        return map;
    }
}
