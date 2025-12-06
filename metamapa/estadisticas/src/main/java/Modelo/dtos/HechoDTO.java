package Modelo.dtos;

import Modelo.Categoria;

import java.util.Date;

public class HechoDTO {
    public int id;
    public CategoriaDTO categoria;
    public UbicacionDTO ubicacion;
    public Date fechaHecho;
    public boolean anonimo;

    public static class CategoriaDTO {
        public Long id;
        public String nombre;

        public String getNombre() {
            return nombre;
        }
    }

    public static class UbicacionDTO {
        public Long id;
        public double latitud;
        public double longitud;
        public String pais;
        public String provincia;
        public String localidad;
        public String coordenadasKey;

        public String getProvincia() {
            return provincia;
        }

        public void setProvincia(String provincia) {
            this.provincia = provincia;
        }
    }
}
