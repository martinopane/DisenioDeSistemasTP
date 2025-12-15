package Modelo.dtos;

import Modelo.Categoria;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import java.time.LocalDate;
import java.util.Date;

public class HechoDTO {
    public int id;
    public CategoriaDTO categoria;
    public UbicacionDTO ubicacion;
    @JsonDeserialize(using = DateFlexibleDeserializer.class)
    public Date fechaHecho;

    public static class CategoriaDTO {
        public Long id;
        public String nombre;

        public CategoriaDTO() {}

        public CategoriaDTO(String nombre) {
            this.nombre = nombre;
        }

        public String getNombre() {
            return nombre;
        }

        public static CategoriaDTO fromString(String value) {
            CategoriaDTO c = new CategoriaDTO();
            c.nombre = value;
            return c;
        }
    }

    public static class UbicacionDTO {
        public Long id;
        public String provincia;

        public String getProvincia() {
            return provincia;
        }

        public void setProvincia(String provincia) {
            this.provincia = provincia;
        }
    }
}
