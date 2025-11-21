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

    public void insertCategoria(Categoria categoria) {
        Categoria categoriaPersistida = RepositorioCategorias.get().saveOrGetCategoria(categoria);

        for (EstadisticaProvinciaCategoria e : categoria.getEstadisticasProvincias()) {
            Provincia provincia = RepositorioProvincias.get().saveOrGetProvincia(e.getProvincia());
            e.setCategoria(categoriaPersistida);
            e.setProvincia(provincia);
            RepositorioEstadisticaProvinciaCategoria.get().insert(e);
        }

        System.out.println("Categoria: " + categoria.getId());

        for (EstadisticaHora e : categoria.getEstadisticaHoras()) {

        }
    }

    public void insertColeccion(Coleccion coleccion) {
        Coleccion coleccionPersistida = RepositorioColecciones.get().saveOrGetColeccion(coleccion);

        for (EstadisticaProvinciaColeccion e : coleccion.getEstadisticaProvincias()){
            Provincia provincia = RepositorioProvincias.get().saveOrGetProvincia(e.getProvincia());
            e.setColeccion(coleccionPersistida);
            e.setProvincia(provincia);
            RepositorioEstadisticaProvinciaColeccion.get().insert(e);
        }
    }

    /*public ArrayList<Categoria> getCategorias(){
        ArrayList<Categoria> categoriasEntidades = (ArrayList<Categoria>) RepositorioCategorias.get().listAll();

        ArrayList<Categoria> categorias = new ArrayList<>();
        for (Categoria c : categoriasEntidades) {
            categorias.add(Mapper.mapCategoria(c));
        }

        return categoriasEntidades;
    }

    public ArrayList<Coleccion> getColecciones(){
        ArrayList<Coleccion> coleccionEntidads = (ArrayList<Coleccion>) RepositorioColecciones.get().listAll();

        ArrayList<Coleccion> colecciones = new ArrayList<>();
        for (ColeccionEntidad c : coleccionEntidads) {
            colecciones.add(Mapper.mapColeccion(c));
        }

        return coleccionEntidads;
    }*/
}
