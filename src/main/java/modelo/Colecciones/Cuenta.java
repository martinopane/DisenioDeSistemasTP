package modelo.Colecciones;

public class Cuenta {
    private String user;
    private boolean defaultAnonimo;
    private Contribuyente contribuyente;
    private Boolean esAdministrador;

    public Cuenta(String user, Contribuyente contribuyente, Boolean esAdministrador) {
        this.user = user;
        this.contribuyente = contribuyente;
        this.esAdministrador = esAdministrador;
        this.defaultAnonimo = false;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public Contribuyente getContribuyente() {
        return contribuyente;
    }

    public void setContribuyente(Contribuyente contribuyente) {
        this.contribuyente = contribuyente;
    }

    public Boolean getEsAdministrador() {
        return esAdministrador;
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
