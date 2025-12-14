package presentacion.Api.administrativa;

import modelo.Colecciones.Cuenta;
import java.util.stream.Collectors;

public class UsuarioDTO {
    public Long id;
    public String usuario;
    public String email;
    public boolean esAdmin;
    public boolean tienePasswordLocal;

    public UsuarioDTO(Cuenta cuenta) {
        this.id = cuenta.getId();
        this.usuario = cuenta.getUser();
        this.email = cuenta.getEmail();
        this.esAdmin = cuenta.getEsAdministrador();
        this.tienePasswordLocal = cuenta.tienePasswordLocal();
    }
}