package modelo.Colecciones;

import com.fasterxml.jackson.annotation.JsonIgnore;
import modelo.Agregador.Agregador;
import modelo.Criterios.CriterioDePertenencia;
import modelo.Criterios.Filtrador;
import modelo.Consenso.Consenso;
import modelo.Colecciones.Fuentes.Fuente;
import persistencia.RepositorioFuentes;
import jakarta.persistence.*;
import persistencia.RepositorioHechos;

import java.util.*;
import java.util.stream.Collectors;

@Entity
@Table(name = "coleccion")
public class Coleccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_coleccion;

    @Column(name = "titulo")
    private String titulo;


    @Column(name = "descripcion")
    private String descripcion;


    @Column(name = "handle", unique = true)
    private String handle;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Cuenta creador;

    @JsonIgnore
    @ManyToMany(mappedBy = "colecciones")
    private List<Hecho> hechos = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "coleccion_id")
    private List<CriterioDePertenencia> criteriosDePertenencia = new ArrayList<>();

    @JsonIgnore
    @ManyToMany(fetch = FetchType.EAGER, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "hecho_coleccion_consensuado",
            joinColumns = @JoinColumn(name = "coleccion_id"),
            inverseJoinColumns = @JoinColumn(name = "hecho_id")
    )
    private List<Hecho> hechosConsensuados = new ArrayList<>();

    @Transient
    private Filtrador filtrador = Filtrador.getInstancia();

    @Transient
    private Consenso consenso;

    @Column(name = "tipo_consenso")
    private String tipoConsenso;

    public Coleccion(Long identificador, String titulo, String descripcion, Cuenta creador, ArrayList<Hecho> hechos, ArrayList<CriterioDePertenencia> criteriosDePertenencia) {
        this.id_coleccion = identificador;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.creador = creador;
        this.hechos = hechos;
        this.criteriosDePertenencia = criteriosDePertenencia;
        this.handle = UUID.randomUUID().toString();
    }

    public Coleccion(){

    }

    public List<Hecho> obtenerHechos() {
        // Obtenemos una List genérica (Hibernate devuelve PersistentBag, no ArrayList)
        List<Hecho> listaHechos = RepositorioHechos.getInstancia().findAll();

        // El filtrador también debería trabajar con interfaces List
        List<Hecho> hechosColeccion = filtrador.filtrarHechos((ArrayList<Hecho>) new ArrayList<>(listaHechos), (ArrayList<CriterioDePertenencia>) criteriosDePertenencia);

        this.hechos = hechosColeccion;
        return hechosColeccion;
    }
    public void completarColeccion(){
        this.handle = UUID.randomUUID().toString();
        this.hechos = obtenerHechos();
        tareaConsenso();
    }

    public List<Hecho> filtrarHechos(ArrayList<CriterioDePertenencia> criterios) {
        return filtrador.filtrarHechos(this.hechos, criterios);
    }

    /*
    public void quitarFuente(Fuente fuente) {
        hechos.removeIf(hecho -> hecho.getFuente().equals(fuente));
    }

    public void agregarFuente(Fuente fuente) {
        ArrayList<Hecho> hechosNuevos = fuente.importarHechos(null);
        hechos.addAll(hechosNuevos);
    }*/

    public Long getIdentificador() {
        return id_coleccion  ;
    }

    public void setIdentificador(Long identificador) {
        this.id_coleccion = identificador;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Cuenta getCreador() {
        return creador;
    }

    public void setCreador(Cuenta creador) {
        this.creador = creador;
    }

    public List<Hecho> getHechos() {
        return hechos;
    }

    public void setHechos(ArrayList<Hecho> hechos) {
        this.hechos = hechos;
    }

    public List<CriterioDePertenencia> getCriteriosDePertenencia() {
        return criteriosDePertenencia;
    }

    public void setCriteriosDePertenencia(ArrayList<CriterioDePertenencia> criteriosDePertenencia) {
        this.criteriosDePertenencia = criteriosDePertenencia;
    }

    public String getHandler() {
        return handle;
    }

    public void setHandler(String handler) {
        this.handle = handler;
    }

    public void setConsenso(Consenso consenso) {
        this.consenso = consenso;
        this.tipoConsenso = consenso.getClass().getSimpleName();
    }

    public Consenso getConsenso() { return this.consenso;}

    public void setCriteriosDePertenencia(List<CriterioDePertenencia> criteriosDePertenencia) {
        this.criteriosDePertenencia = (ArrayList<CriterioDePertenencia>) criteriosDePertenencia;
    }


    public String getTipoConsenso() {
        return tipoConsenso;
    }

    public void setTipoConsenso(String tipoConsenso) {
        this.tipoConsenso = tipoConsenso;
    }

    public List<Hecho> getHechosConsensuados() {
        return hechosConsensuados;
    }

    public void setHechosConsensuados(List<Hecho> hechosConsensuados) {
        this.hechosConsensuados = hechosConsensuados;
    }

    public void setHechos(List<Hecho> hechos) {
        this.hechos = hechos;
    }

    public static boolean esValida(Coleccion coleccion, List<String> errores) {

        if (coleccion == null) {
            errores.add("La colección no puede ser nula.");
            return false;
        }

        return true;
    }

    @Override
    public String toString() {
        return "Coleccion{" +
                "identificador='" + id_coleccion + '\'' +
                ", titulo=" + titulo +
                '}';

    }

    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();

        map.put("id", this.id_coleccion);
        map.put("titulo", this.titulo);
        map.put("descripcion", this.descripcion);
        map.put("handle", this.handle); //


        if (this.creador != null) {
            map.put("creador", this.creador.getUser());
        }

        if (this.consenso != null) {

            map.put("consenso", this.consenso.getClass().getSimpleName());
        }



        if (this.criteriosDePertenencia != null && !this.criteriosDePertenencia.isEmpty()) {
            map.put("criterios", this.criteriosDePertenencia.stream()
                    .map(CriterioDePertenencia::toString)
                    .collect(Collectors.toList()));
        } else {
            map.put("criterios", "Todos");
        }

        if (this.hechosConsensuados != null && !this.hechosConsensuados.isEmpty()) {
            List<Map<String, Object>> listaHechos = this.hechosConsensuados.stream().map(h -> {
                Map<String, Object> dto = new HashMap<>();
                dto.put("id", h.getId());
                dto.put("titulo", h.getTitulo());
                dto.put("descripcion", h.getDescripcion());
                // Agregamos categoría si existe para que se vea el icono/color en el front
                if (h.getCategoria() != null) {
                    dto.put("categoria", h.getCategoria().getNombre());
                }
                return dto;
            }).collect(Collectors.toList());

            map.put("hechos_consensuados", listaHechos);
        } else {
            map.put("hechos_consensuados", new ArrayList<>());
        }

         return map;
    }

    public void tareaConsenso() {
        List<Fuente> fuentesDisponibles = RepositorioFuentes.get().findAll();
        for(Hecho h : this.hechos) {
            if(consenso.consensuado(h,fuentesDisponibles)){
                hechosConsensuados.add(h);
            }
        }
    }

    public boolean cumpleConsenso(Hecho hecho) {

        if (this.consenso == null) {
            return true;
        }
        List<Fuente> fuentesDisponibles = RepositorioFuentes.get().findAll();
        return this.consenso.consensuado(hecho, new ArrayList<>(fuentesDisponibles));
    }



    public long  getId() {
        return id_coleccion;
    }
}

