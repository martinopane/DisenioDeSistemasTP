package persistencia;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import java.util.Optional;

import modelo.Colecciones.Coleccion;

import static java.util.Arrays.asList;

public class RepositorioColecciones {
    private static RepositorioColecciones instancia;

    // Constructor privado para evitar instanciación externa
    private RepositorioColecciones() {
        // inicialización
    }

    // Metodo estático para obtener la instancia única
    public static RepositorioColecciones get() {
        if (instancia == null) {
            instancia = new RepositorioColecciones();
        }
        return instancia;
    }

    private final List<Coleccion> colecciones = new ArrayList<>();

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

    public Optional<Coleccion> getColeccion(String idBuscado) {
        return this.getColecciones().stream()
                .filter(c -> c.getIdentificador().equals(idBuscado))
                .findFirst();
        // Implementación alternativa sin Optional:
        /*
        for (Coleccion coleccion : getColecciones()) {
            if (coleccion.getIdentificador().equals(id)) {
                return coleccion;
            }
        }
        return null; // o lanzar una excepción si no se encuentra
        */
    }

    public Coleccion agregarColeccion(Coleccion nuevaColeccion) {
        List<String> errores = new ArrayList<>();

        if (!Coleccion.esValida(nuevaColeccion, errores)) {
            throw new IllegalArgumentException("Colección inválida: " + String.join(", ", errores));
        }

        colecciones.add(nuevaColeccion);
        return nuevaColeccion;
    }

    public void actualizarColeccion(String id, Coleccion coleccion) {
        colecciones.removeIf(c -> c.getIdentificador().equals(id));
        colecciones.add(coleccion);
    }


}