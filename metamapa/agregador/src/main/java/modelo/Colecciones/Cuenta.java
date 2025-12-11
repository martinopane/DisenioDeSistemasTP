package modelo.Colecciones;

import jakarta.persistence.*;
import modelo.SolicitudEliminacion.SolicitudEliminacion;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "cuentas")

public class Cuenta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long id;

    @Column(name = "keycloak_id", unique = true)
    private String keycloakId;

    @Column(name = "email")
    private String email;

    @Column(name = "nombre_usuario", unique = true, nullable = false)
    private String user;

    @Column(name = "password_hash", nullable = true)
    private String passwordHash;


    @Column(name = "defaultAnonimo")
    private boolean defaultAnonimo;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "id_contribuyente", referencedColumnName = "id_contribuyente")
    private Contribuyente contribuyente;


    @Column(name = "esAdmin")
    private Boolean esAdministrador;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "cuenta_roles",
            joinColumns = @JoinColumn(name = "cuenta_id"),
            inverseJoinColumns = @JoinColumn(name = "rol_id")
    )
    private List<Rol> roles = new ArrayList<>();


    @OneToMany(mappedBy = "solicitante")
    private List<SolicitudEliminacion> solicitudesRealizadas;

    @OneToMany(mappedBy = "resueltoPor")
    private List<SolicitudEliminacion> solicitudesResueltas;

    public Cuenta(String user, Contribuyente contribuyente, Boolean esAdministrador) {
        this.user = user;
        this.contribuyente = contribuyente;
        this.esAdministrador = esAdministrador;
        this.defaultAnonimo = false;
    }

    public Cuenta() {

    }

    public Cuenta(String admin, String mail) {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public Boolean getEsAdministrador() {
        // si el valor en la BD es nulo, asumimos que no es admin.
        return esAdministrador != null && esAdministrador;
    }
    public void setEsAdministrador(Boolean esAdministrador) {
        this.esAdministrador = esAdministrador;
    }


    public String getKeycloakId() { return keycloakId; }
    public void setKeycloakId(String keycloakId) { this.keycloakId = keycloakId; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Rol> getRoles() { return roles; }
    public void setRoles(List<Rol> roles) { this.roles = roles; }
    public void agregarRol(Rol rol) { this.roles.add(rol); }
    public void setContribuyente(Contribuyente contribuyente) { this.contribuyente = contribuyente;   }
    public Contribuyente getContribuyente() {
        return contribuyente;
    }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public boolean tienePasswordLocal() {
        return this.passwordHash != null && !this.passwordHash.isEmpty();
    }


}
