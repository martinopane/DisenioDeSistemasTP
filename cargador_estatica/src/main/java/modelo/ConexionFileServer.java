package modelo;

import java.io.FileOutputStream;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;

public class ConexionFileServer {

    public void agregarDataset(){

    }

    public void descargarDataset(String serverUrl, String filename, String saveAs) throws IOException {
        URL url = new URL(serverUrl + "/files/" + filename);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        if (conn.getResponseCode() == 200) {
            try (InputStream in = conn.getInputStream();
                 FileOutputStream out = new FileOutputStream(saveAs)) {
                in.transferTo(out);
            }
            System.out.println("Archivo descargado como " + saveAs);
        } else {
            System.out.println("Error al descargar: " + conn.getResponseCode());
        }
    }
}
