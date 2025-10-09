package Modelo;

import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public abstract class Estadistica {
    private Date fecha;
    protected static final String CSV_SEPARATOR = ",";
    protected static final String CSV_HEADER = "Fecha,Valor,Cantidad";

    public void calcularEstadistica(Hecho hecho){
        // Implementación base - debe ser sobrescrita por las clases hijas
        // Las clases hijas implementarán la lógica específica de cálculo
    }

    public void generarCSV(){
        // Implementación base para generar CSV
        // Las clases hijas pueden sobrescribir este método para personalizar la salida
        try {
            String fileName = "estadistica_" + new SimpleDateFormat("yyyyMMdd_HHmmss").format(fecha) + ".csv";
            FileWriter writer = new FileWriter(fileName);
            
            // Escribir encabezado
            writer.append(CSV_HEADER);
            writer.append("\n");
            
            // Escribir datos específicos (debe ser implementado por las clases hijas)
            escribirDatosCSV(writer);
            
            writer.flush();
            writer.close();
            System.out.println("Archivo CSV generado: " + fileName);
            
        } catch (IOException e) {
            System.err.println("Error al generar archivo CSV: " + e.getMessage());
        }
    }
    
    // Método abstracto para que las clases hijas implementen la escritura específica de datos
    protected abstract void escribirDatosCSV(FileWriter writer) throws IOException;

    /* CONSTRUCTOR, GETTERS Y SETTERS */

    public Estadistica(Date fecha) {
        this.fecha = fecha;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
}
