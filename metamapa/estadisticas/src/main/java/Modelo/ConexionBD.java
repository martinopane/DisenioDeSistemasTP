package Modelo;

import Persistencia.BDUtils;
import Persistencia.Mappers.*;
import Persistencia.Repositorios.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.List;

public class ConexionBD {
    public void insertCategoria(Categoria categoria){
        EntityManager em = BDUtils.getEntityManager();
        List<Provincia> provincias = RepositorioProvincias.get().listAll();

        Categoria finalCategoria = categoria;

        Provincia provinciaMasReportada = provincias.stream()
                .filter(p -> p.getNombre()
                        .equals(finalCategoria.getProvinciaMasReportada().getNombre()))
                .findFirst().orElse(null);

        if(provinciaMasReportada == null){
            provinciaMasReportada = RepositorioProvincias.get().insert(categoria.getProvinciaMasReportada());
            categoria.setProvinciaMasReportada(provinciaMasReportada);
            provincias.add(provinciaMasReportada);
        }

        categoria.setProvinciaMasReportada(provinciaMasReportada);
        categoria = RepositorioCategorias.get().insert(categoria);

        for(EstadisticaProvinciaCategoria e : categoria.getEstadisticasProvincias()){
            Provincia provincia = provincias.stream()
                                    .filter(p -> p.getNombre()
                                    .equals(e.getProvincia().getNombre()))
                                    .findFirst().orElse(null);

            e.setProvincia(provincia);
            e.setCategoria(categoria);
            RepositorioEstadisticaProvinciaCategoria.get().insert(e);
        }

        for(EstadisticaHora e : categoria.getEstadisticaHoras()){
            e.setCategoria(categoria);
            RepositorioEstadisticaHora.get().insert(e);
        }
    }

    public void insertColeccion(Coleccion coleccion){
        List<Provincia> provincias = RepositorioProvincias.get().listAll();

        Coleccion finalColeccion = coleccion;
        Provincia provinciaMasReportada = provincias.stream()
                .filter(p -> p.getNombre().equals(finalColeccion.getProvinciaMasReportada().getNombre()))
                .findFirst().orElse(null);

        if(provinciaMasReportada == null){
            provinciaMasReportada = RepositorioProvincias.get().insert(coleccion.getProvinciaMasReportada());
            coleccion.setProvinciaMasReportada(provinciaMasReportada);
            provincias.add(provinciaMasReportada);
        }

        coleccion.setProvinciaMasReportada(provinciaMasReportada);
        coleccion = RepositorioColecciones.get().insert(coleccion);

        for (EstadisticaProvinciaColeccion e : coleccion.getEstadisticaProvincias()){
            Provincia provincia = provincias.stream()
                            .filter(p -> p.getNombre()
                                    .equals(e.getProvincia().getNombre()))
                            .findFirst().orElse(null);
            e.setProvincia(provincia);
            e.setColeccion(coleccion);
            RepositorioEstadisticaProvinciaColeccion.get().insert(e);
        }
    }

    public void insertarEstadisticasGenerales(EstadisticasGenerales estadisticasGenerales){
        Categoria categoriaEntidad = RepositorioCategorias.get().findByName(estadisticasGenerales.getCategoriaMasReportada().getNombre());
        estadisticasGenerales.setCategoriaMasReportada(categoriaEntidad);
        RepositorioEstadisticasGenerales.get().insert(estadisticasGenerales);
    }

    public ArrayList<Categoria> getCategorias(){
        ArrayList<Categoria> categoriasEntidades = (ArrayList<Categoria>) RepositorioCategorias.get().listAll();

        ArrayList<Categoria> categorias = new ArrayList<>();
        /*for (Categoria c : categoriasEntidades) {
            categorias.add(Mapper.mapCategoria(c));
        }*/

        return categoriasEntidades;
    }

    public ArrayList<Coleccion> getColecciones(){
        ArrayList<Coleccion> coleccionEntidads = (ArrayList<Coleccion>) RepositorioColecciones.get().listAll();

        /*ArrayList<Coleccion> colecciones = new ArrayList<>();
        for (ColeccionEntidad c : coleccionEntidads) {
            colecciones.add(Mapper.mapColeccion(c));
        }*/

        return coleccionEntidads;
    }

    private Provincia getOrCreateProvincia(EntityManager em, Provincia provincia) {
        if (provincia == null || provincia.getNombre() == null) {
            return null;
        }

        try {
            // Busco una provincia existente con el mismo nombre
            return em.createQuery(
                            "SELECT p FROM Provincia p WHERE p.nombre = :nombre", Provincia.class)
                    .setParameter("nombre", provincia.getNombre())
                    .getSingleResult();

        } catch (NoResultException e) {
            // No existe → la creo y la persisto
            em.persist(provincia);
            return provincia;
        }
    }
}
