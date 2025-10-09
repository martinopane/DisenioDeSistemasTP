package Modelo;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class EstadisticaHora extends Estadistica {
    private int hora;
    private int cantidad;

    @Override
    public void calcularEstadistica(Hecho hecho) {
        if(hecho.obtenerHora() == hora){
            cantidad++;
        }
    }

    @Override
    protected void escribirDatosCSV(FileWriter writer) throws IOException {
        // Escribir datos específicos de estadística por hora
        writer.append(new SimpleDateFormat("yyyy-MM-dd").format(getFecha()));
        writer.append(CSV_SEPARATOR);
        writer.append(String.valueOf(hora));
        writer.append(CSV_SEPARATOR);
        writer.append(String.valueOf(cantidad));
        writer.append("\n");
    }

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public EstadisticaHora(Date fecha, int hora, int cantidad) {
        super(fecha);
        this.hora = hora;
        this.cantidad = cantidad;
    }

    public EstadisticaHora(Date fecha) {
        super(fecha);
        this.hora = 0;
        this.cantidad = 0;
    }

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
