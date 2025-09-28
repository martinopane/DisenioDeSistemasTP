package modelo.example;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import modelo.Conversor;
import modelo.ConversorCSV;
import persistencia.Hecho;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.file.*;
import java.util.ArrayList;

public class FileServer {
    public static void main(String[] args) throws Exception {
        int port = 8080;

        // Definimos la carpeta base: src/main/resources
        Path baseDir = Path.of("src/main/resources").toAbsolutePath();

        if (!Files.exists(baseDir)) {
            Files.createDirectories(baseDir);
        }

        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        // Contexto para descargar archivos
        server.createContext("/files", new FileDownloadHandler(baseDir));

        // Contexto para subir archivos
        server.createContext("/upload", new FileUploadHandler(baseDir));

        server.setExecutor(null); // usa el executor por defecto
        server.start();

        System.out.println("Servidor iniciado en http://localhost:" + port);
        System.out.println("Sirviendo y guardando archivos en: " + baseDir);
    }

    // ----------------- Descargar archivos -----------------
    static class FileDownloadHandler implements HttpHandler {
        private final Path baseDir;

        public FileDownloadHandler(Path baseDir) {
            this.baseDir = baseDir;
        }

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String requestedFile = exchange.getRequestURI().getPath().replace("/files/", "");
            Path filePath = baseDir.resolve(requestedFile).normalize();

            if (!filePath.startsWith(baseDir)) {
                exchange.sendResponseHeaders(403, -1); // Forbidden
                return;
            }

            if (Files.exists(filePath) && !Files.isDirectory(filePath)) {
                byte[] fileBytes = Files.readAllBytes(filePath);
                exchange.sendResponseHeaders(200, fileBytes.length);
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(fileBytes);
                }
            } else {
                String msg = "Archivo no encontrado: " + requestedFile;
                exchange.sendResponseHeaders(404, msg.length());
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(msg.getBytes());
                }
            }
        }
    }

    // ----------------- Subir archivos -----------------
    static class FileUploadHandler implements HttpHandler {
        private final Path baseDir;

        public FileUploadHandler(Path baseDir) {
            this.baseDir = baseDir;
        }

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(405, -1); // Method Not Allowed
                return;
            }

            // Leer todo el body como bytes
            byte[] body = exchange.getRequestBody().readAllBytes();

            // Nombre de archivo (query param ?name=archivo.txt)
            String query = exchange.getRequestURI().getQuery();
            String filename = "upload_" + System.currentTimeMillis(); // por defecto
            if (query != null && query.startsWith("name=")) {
                filename = query.substring(5);
            }

            Path filePath = baseDir.resolve(filename).normalize();

            if (!filePath.startsWith(baseDir)) {
                exchange.sendResponseHeaders(403, -1); // Forbidden
                return;
            }

            Files.write(filePath, body, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);

            String msg = "Archivo subido como: " + filePath.getFileName();
            exchange.sendResponseHeaders(200, msg.length());
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(msg.getBytes());
            }
        }
    }
}
