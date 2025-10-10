package modelo.Colecciones;


import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class HechoDinamico extends Hecho {
    @Id
    @GeneratedValue
    private Contribuyente contribuyente;
    private Cuenta Administrador;
    private EstadoHecho estadoHecho;
    private String sugerencia;

    public void aceptar(String sugerencia){
        this.sugerencia = sugerencia;

        if(sugerencia == null){
            estadoHecho = EstadoHecho.ACEPTADA;
        }
        else {
            this.sugerencia = sugerencia;
            estadoHecho = EstadoHecho.ACEPTADA_CON_SUGERENCIA;
        }
    }

    public void rechazar(){
        this.estadoHecho = EstadoHecho.RECHAZADA;
    }

    public HechoDinamico(Contribuyente contribuyente, Cuenta administrador) {
        this.contribuyente = contribuyente;
        Administrador = administrador;
        this.estadoHecho = EstadoHecho.PENDIENTE;
    }

    public Contribuyente getContribuyente() {
        return contribuyente;
    }

    public void setContribuyente(Contribuyente contribuyente) {
        this.contribuyente = contribuyente;
    }

    public Cuenta getAdministrador() {
        return Administrador;
    }

    public void setAdministrador(Cuenta administrador) {
        Administrador = administrador;
    }

    public EstadoHecho getEstadoHecho() {
        return estadoHecho;
    }

    public void setEstadoHecho(EstadoHecho estadoHecho) {
        this.estadoHecho = estadoHecho;
    }

    public String getSugerencia() {
        return sugerencia;
    }

    public void setSugerencia(String sugerencia) {
        this.sugerencia = sugerencia;
    }
}
