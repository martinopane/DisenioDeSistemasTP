package persistencia;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import modelo.Colecciones.Coleccion;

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

    // Métodos del repositorio...
}