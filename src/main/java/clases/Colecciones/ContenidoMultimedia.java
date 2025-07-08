package clases.Colecciones;

public class ContenidoMultimedia {
    private String path;
    private Multimedia formato;

    public ContenidoMultimedia(String path, Multimedia formato) {
        this.path = path;
        this.formato = formato;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public Multimedia getFormato() {
        return formato;
    }

    public void setFormato(Multimedia formato) {
        this.formato = formato;
    }
}
