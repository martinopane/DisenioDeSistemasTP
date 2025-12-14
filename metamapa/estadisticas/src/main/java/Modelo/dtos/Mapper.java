package Modelo.dtos;

import Modelo.*;

import java.util.Objects;

public class Mapper {
    public static Hecho fromDTO(HechoDTO dto) {
        Hecho hecho = new Hecho();

        hecho.setId(dto.id);
        hecho.setFechaHecho(dto.fechaHecho);
        Categoria categoria = new Categoria(dto.categoria.getNombre());
        hecho.setCategoria(categoria);
        String provinciaNombre;
        if(dto.ubicacion.getProvincia() == null){
            provinciaNombre = "Indefinido";
        }
        else{
            provinciaNombre = dto.ubicacion.getProvincia();
        }
        Provincia provincia = new Provincia(provinciaNombre);
        hecho.setProvincia(provincia);

        return hecho;
    }

    public static Coleccion fromDTO(ColeccionDTO dto) {
        Coleccion coleccion = new Coleccion();

        coleccion.setHandle(dto.getHandle());
        coleccion.setNombre(dto.getNombre());

        return coleccion;
    }

    public static Solicitud fromDTO(SolicitudDTO dto) {
        Solicitud solicitud = new Solicitud(dto.getId_hecho(), Objects.equals(dto.getEstado(), "Pendiente"));

        return solicitud;
    }
}
