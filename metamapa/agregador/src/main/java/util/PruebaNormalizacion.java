package util;

import modelo.Agregador.Agregador;
import modelo.Colecciones.Categoria;
import modelo.Colecciones.Hecho;
import modelo.Colecciones.Ubicacion;
import modelo.Colecciones.Origen;
import persistencia.JPAUtil;

import java.time.LocalDate;

public class PruebaNormalizacion {

    public static void probarNormalizacionManual() {
        // Iniciar transacción explícita
        // Esto es necesario para que RepositorioHechos.save() pueda ejecutar todo en una sesión
        try {
            System.out.println("--- INICIANDO PRUEBA MANUAL DE NORMALIZACIÓN ---");

            // Inicializar el contexto JPA
            JPAUtil.getEntityManager();

            // --- 1. Crear Hecho con datos NO NORMALIZADOS ---

            Ubicacion ubicacionSucia = new Ubicacion(
                    -34.6037, -58.3816, // Latitud/Longitud
                    "REPÚBLICA ARGENTINA", // Normaliza a "ARGENTINA"
                    "CABA", // Normaliza a "CIUDAD AUTONOMA DE BUENOS AIRES"
                    "Monserrat"
            );

            // Usamos el constructor de Categoria que sí establece el nombre
            Categoria categoriaSucia = new Categoria("FUEGO"); // Normaliza a "INCENDIO"

            Hecho hechoPrueba = new Hecho();

            // Asignación de valores con setters
            // Título debe ser único para evitar el filtro de duplicados
            hechoPrueba.setTitulo("Hecho de Prueba Normalización - " + System.currentTimeMillis());
            hechoPrueba.setDescripcion("Descripción de un hecho para forzar la normalización de datos.");
            hechoPrueba.setCategoria(categoriaSucia);
            hechoPrueba.setUbicacion(ubicacionSucia);
            hechoPrueba.setFechaHecho(LocalDate.of(2025, 1, 15));
            hechoPrueba.setOrigen(Origen.DATASET);


            System.out.println("Hecho Original (Antes de Normalizar/Guardar):");
            // Ahora getNombre() NO es null
            System.out.println("  Categoría: " + hechoPrueba.getCategoria().getNombre());
            System.out.println("  Ubicación País: " + hechoPrueba.getUbicacion().getPais());
            System.out.println("  Ubicación Ciudad: " + hechoPrueba.getUbicacion().getCiudad());

            // --- 2. Ejecutar el Agregador y la Persistencia ---
            Agregador agregador = Agregador.getInstancia();
            agregador.agregarHecho(hechoPrueba); // Esto incluye normalización y save()

            System.out.println("--- VERIFICACIÓN POST-NORMALIZACIÓN (en memoria) ---");
            System.out.println("Hecho Final (En Memoria):");
            System.out.println("  Categoría Normalizada: " + hechoPrueba.getCategoria().getNombre());
            System.out.println("  Ubicación País Normalizado: " + hechoPrueba.getUbicacion().getPais());
            System.out.println("  Ubicación Ciudad Normalizada: " + hechoPrueba.getUbicacion().getCiudad());

            System.out.println("--- FIN PRUEBA MANUAL DE NORMALIZACIÓN ---");

        } catch (Exception e) {
            System.err.println("Ocurrió un error en la prueba de normalización: " + e.getMessage());
            e.printStackTrace();
        }
    }
}