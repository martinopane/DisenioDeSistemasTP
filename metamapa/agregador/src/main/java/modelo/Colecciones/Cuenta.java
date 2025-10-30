package modelo.Colecciones;

import jakarta.persistence.*;
import modelo.SolicitudEliminacion.SolicitudEliminacion;

import java.util.List;

@Entity
@Table(name = "cuentas")

public class Cuenta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long id;

    @Column(name = "nombre_usuario", unique = true, nullable = false)
    private String user;

    @Column(name = "pass")
    private String pass;

    @Column(name = "defaultAnonimo")
    private boolean defaultAnonimo;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "id_contribuyente", referencedColumnName = "id_contribuyente", nullable = false)
    private Contribuyente contribuyente;


    @Column(name = "esAdmin")
    private Boolean esAdministrador;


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

    public void setPass(String pass) {
        this.pass = pass;
    }

    public Contribuyente getContribuyente() {
        return contribuyente;
    }

    public void setContribuyente(Contribuyente contribuyente) {
        this.contribuyente = contribuyente;
    }

    public Boolean getEsAdministrador() {
        // si el valor en la BD es nulo, asumimos que no es admin.
        return esAdministrador != null && esAdministrador;
    }

    public void setEsAdministrador(Boolean esAdministrador) {
        this.esAdministrador = esAdministrador;
    }


    public boolean isDefaultAnonimo() {
        return defaultAnonimo;
    }

    public void setDefaultAnonimo(boolean defaultAnonimo) {
        this.defaultAnonimo = defaultAnonimo;
    }


}
