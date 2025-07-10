package persistencia;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import modelo.Colecciones.Coleccion;
import modelo.Colecciones.Hecho;

import static java.util.Arrays.asList;

public class RepositorioColecciones {
    private static RepositorioColecciones instancia;
    
    // Constructor privado para evitar instanciación externa
    private RepositorioColecciones() {
        // inicialización
    }

    // Método estático para obtener la instancia única
    public static RepositorioColecciones get() {
        if (instancia == null) {
            instancia = new RepositorioColecciones();
        }
        return instancia;
    }

    public List<Coleccion> getColecciones() {
        // Lógica para inicializar el repositorio, como cargar datos desde un archivo o base de datos
        Coleccion mimi = new Coleccion("Mimi", "Perro", "Holis", null, null, null);
        //mimi.setId(1);
        //mimi.setNombre("Mimi");
        //mimi.setRaza(Raza.PERRO);
        //Coleccion felix = new Coleccion();
        //.setId(2);
        //felix.setNombre("Felix");
        //felix.setRaza(Raza.GATO);
        //Coleccion bob = new Coleccion();
        //bob.setId(3);
        //bob.setNombre("Bob");
        //bob.setRaza(Raza.GATO);
        //Coleccion pachi = new Coleccion();
       //pachi.setId(4);
        //pachi.setNombre("Pachi");
        //pachi.setRaza(Raza.PERRO);
        //pachi.setActiva(false);
        return asList(mimi);
        //return asList(mimi, felix, bob, pachi);
    }

    public Coleccion getColeccion(String id){
        //aca habria q buscarlo a la base
        Coleccion coleccion = new Coleccion(id, "Perro", "Holis", null, null, null);
        return coleccion;
    }

    public void postColeccion(Coleccion coleccion) {
        //aca habria que ponerlo en la base
    }

    public List<Hecho> getHechosColeccion(String id){
        // aca habria que buscarlo en la base
        Coleccion coleccion = new Coleccion(id, "Perro", "Holis", null, null, null);
        return coleccion.getHechos();
    }

    public Hecho getHechoColeccion(String idColeccion, String idHecho){
        // aca habria que buscarlo en la base
        return null;
    }

    // Métodos del repositorio...
}