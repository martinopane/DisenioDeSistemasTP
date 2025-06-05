package clases;

import java.time.LocalDate;
import java.util.ArrayList;

public class Hecho {
    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private Ubicacion ubicacion;
    private LocalDate fechaHecho;
    private LocalDate fechaCarga;
    private Origen origen;
    private Boolean visible;
    private Boolean anonimo;
    private ArrayList<ContenidoMultimedia> multimedias;
    private ArrayList<Etiqueta> etiquetas;


}
