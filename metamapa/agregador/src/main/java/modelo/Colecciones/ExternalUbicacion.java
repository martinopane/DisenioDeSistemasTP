package modelo.Colecciones;

public class ExternalUbicacion {
    private static ExternalUbicacion instancia;

    private ExternalUbicacion() {

    }

    public String getPais(int latitud, int longitud) {
        return "";
    }

    public String getLocalidad(int latitud, int longitud){
        return "";
    }

    public static ExternalUbicacion getInstancia() {
        if(instancia == null){
            instancia = new ExternalUbicacion();
        }

        return instancia;
    }
}
