package modelo.Colecciones;

import java.time.LocalDate;

public class Contribuyente extends Cuenta {
    private String nombre;
    private String apellido;
    private LocalDate fechaNacimiento;
    private boolean defaultAnonimo;

    public Contribuyente(String nombre, String apellido, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.defaultAnonimo = false;
    }

    public int calcularEdad(){
        return (int) (LocalDate.now().getYear() - fechaNacimiento.getYear());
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

    public boolean isDefaultAnonimo() {
        return defaultAnonimo;
    }

    public void setDefaultAnonimo(boolean defaultAnonimo) {
        this.defaultAnonimo = defaultAnonimo;
    }
}
