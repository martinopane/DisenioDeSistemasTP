// Archivo: agregador/src/main/java/modelo/Colecciones/Persona.java
package modelo.Colecciones;

// 1. Importar anotaciones de JPA
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.Period;

// 2. Añadir anotaciones de Entidad
@Entity
@Table(name = "persona")
public class Persona { //TODO:  esta tmp se usa

    // 3. Añadir un ID para la tabla
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_persona;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "apellido")
    private String apellido;

    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;

    // 4. Constructor vacío para JPA
    public Persona() {
    }


    public Persona(String nombre, String apellido, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
    }

    public int calcularEdad() {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    // --- Getters y Setters (necesarios para JPA) ---
    public Long getId_persona() {
        return id_persona;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
}