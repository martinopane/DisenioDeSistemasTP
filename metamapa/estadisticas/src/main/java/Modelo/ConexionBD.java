package Modelo;

import Persistencia.*;
import Persistencia.Mappers.*;
import Persistencia.Repositorios.*;

import java.util.ArrayList;
import java.util.List;

public class ConexionBD {

    public void insertCategoria(Categoria categoria){
        CategoriaEntidad c = RepositorioCategorias.get().findByName(categoria.getNombre());
        List<ProvinciaEntidad> provincias = RepositorioProvincias.get().listAll();
        ProvinciaEntidad provincia = provincias.stream().filter(p -> p.getNombre().equals(categoria.getProvinciaMasReportada().getNombre())).findFirst().orElse(null);
        if(c == null){
            CategoriaEntidad nuevaCategoria = new CategoriaEntidad(categoria.getNombre(),provincia, categoria.getHoraMasReportada());
            c = RepositorioCategorias.get().insert(nuevaCategoria);
        } else {
            c.setHoraMasReportada(categoria.getHoraMasReportada());
            c.setProvinciaMasReportada(provincia);
            RepositorioCategorias.get().update(c);
        }

        //upload estadisticas provincia
        for (EstadisticaProvincia e : categoria.getEstadisticasProvincias()){
            ProvinciaEntidad provinciaEntidad = provincias.stream().filter(p -> p.getNombre().equals(e.getProvincia().getNombre())).findFirst().orElse(null);
            EstadisticaProvinciaEntidadCategoria estadistica = new EstadisticaProvinciaEntidadCategoria(provinciaEntidad,e.getCantidad(),c);
            RepositorioEstadisticaCategoriaProvincia.get().insert(estadistica);
        }

        //upload estadisticas horas
        for(EstadisticaHora h : categoria.getEstadisticaHoras()){
            EstadisticaHoraEntidad estadistica = new EstadisticaHoraEntidad(h.getHora(),h.getCantidad(), c);
            RepositorioEstadisticaHora.get().insert(estadistica);
        }
    }

    public void insertColeccion(Coleccion coleccion){
        ColeccionEntidad c = RepositorioColecciones.get().findByHandle(coleccion.getHandle());
        List<ProvinciaEntidad> provincias = RepositorioProvincias.get().listAll();
        ProvinciaEntidad provincia = provincias.stream().filter(p -> p.getNombre().equals(coleccion.getProvinciaMasReportada().getNombre())).findFirst().orElse(null);

        if(c == null){
            ColeccionEntidad nuevaColeccion = new ColeccionEntidad(coleccion.getHandle(),provincia);
            c = RepositorioColecciones.get().insert(nuevaColeccion);
        } else {
            c.setProvincia(provincia);
            RepositorioColecciones.get().update(c);
        }

        for (EstadisticaProvincia e : coleccion.getEstadisticaProvincias()){
            ProvinciaEntidad provinciaEntidad = provincias.stream().filter(p -> p.getNombre().equals(e.getProvincia().getNombre())).findFirst().orElse(null);
            EstadisticaProvinciaEntidadColeccion estadistica = new EstadisticaProvinciaEntidadColeccion(provinciaEntidad,e.getCantidad(),c);
            RepositorioEstadisticaColeccionProvincia.get().insert(estadistica);
        }
    }

    public void insertarEstadisticasGenerales(EstadisticasGenerales estadisticasGenerales){
        CategoriaEntidad categoriaEntidad = RepositorioCategorias.get().findByName(estadisticasGenerales.getCategoriaMasReportada().getNombre());
        EstadisticasGeneralesEntidad e = new EstadisticasGeneralesEntidad(categoriaEntidad, estadisticasGenerales.getCantidadSpam());
        RepositorioEstadisticasGenerales.get().insert(e);
    }

    public ArrayList<Categoria> getCategorias(){
        ArrayList<CategoriaEntidad> categoriasEntidades = (ArrayList<CategoriaEntidad>) RepositorioCategorias.get().listAll();

        ArrayList<Categoria> categorias = new ArrayList<>();
        for (CategoriaEntidad c : categoriasEntidades) {
            categorias.add(Mapper.mapCategoria(c));
        }

        return categorias;
    }

    public ArrayList<Coleccion> getColecciones(){
        ArrayList<ColeccionEntidad> coleccionEntidads = (ArrayList<ColeccionEntidad>) RepositorioColecciones.get().listAll();

        ArrayList<Coleccion> colecciones = new ArrayList<>();
        for (ColeccionEntidad c : coleccionEntidads) {
            colecciones.add(Mapper.mapColeccion(c));
        }

        return colecciones;
    }
}
