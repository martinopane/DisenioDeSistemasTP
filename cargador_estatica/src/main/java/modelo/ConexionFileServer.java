package modelo;

import java.io.FileOutputStream;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;

public class ConexionFileServer {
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

    public static void agregarDataset(String serverUrl, File file) throws IOException {
        String targetUrl = serverUrl + "/upload?name=" + file.getName();
        URL url = new URL(targetUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setDoOutput(true);
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/octet-stream");

        try (OutputStream out = conn.getOutputStream();
             FileInputStream in = new FileInputStream(file)) {
            in.transferTo(out);
        }

        int responseCode = conn.getResponseCode();
        if (responseCode == 200) {
            try (InputStream in = conn.getInputStream()) {
                System.out.println(new String(in.readAllBytes()));
            }
        } else {
            System.out.println("Error al subir archivo: " + responseCode);
        }
    }
}
