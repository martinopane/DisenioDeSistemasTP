package presentacion.dtos;

import Modelo.*;
import Persistencia.Repositorios.RepositorioGeneracion;

import java.util.List;
import java.util.Map;

public class CategoriaDTO extends CategoriasDTO {
    private List<EstadisticaProvinciaCategoria> estadisticasProvincias;
    private List<EstadisticaHoraCategoria> estadisticasHoras;

    public CategoriaDTO(String nombre, int idCategoria, int hechosTotales, List<EstadisticaProvinciaCategoria> estadisticasProvincias, List<EstadisticaHoraCategoria> estadisticasHoras) {
        super(nombre, idCategoria, hechosTotales);
        this.estadisticasProvincias = estadisticasProvincias;
        this.estadisticasHoras = estadisticasHoras;
    }

    @Override
    public Map<String, Object> toMap() {
        Map<String, Object> map = super.toMap();
        map.put("estadisticasProvincias", estadisticasProvincias.stream().map(EstadisticaProvincia::toMap).toList());
        map.put("estadisticasHoras", estadisticasHoras.stream().map(EstadisticaHora::toMap).toList());
        return map;
    }
}
