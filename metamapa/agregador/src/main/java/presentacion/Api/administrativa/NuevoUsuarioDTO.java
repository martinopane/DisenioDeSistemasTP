package presentacion.Api.administrativa;

public class NuevoUsuarioDTO {
    public String usuario;
    public String password;
    public String email;
    public String nombre;
    public Boolean esAdmin;

    // Constructor vacío necesario para Javalin/Jackson
    public NuevoUsuarioDTO() {}
}