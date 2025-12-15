package modelo.SolicitudEliminacion;

import java.util.regex.Pattern;

public class DetectorSpam {
    private static DetectorSpam instancia;
    private static final int UMBRAL_SPAM = 10;

    private final Pattern patronUrl = Pattern.compile("https?://\\S+\\.\\S+");

    private final Pattern patronCaracteresRepetidos = Pattern.compile("(.)\\1{4,}");

    private DetectorSpam() {}

    public static DetectorSpam getInstancia() {
        if(instancia == null) {
            instancia = new DetectorSpam();
        }
        return instancia;
    }

    public Boolean esSpam(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            return false;
        }

        int puntaje = 0;

        if (descripcion.length() > 15 && !descripcion.contains(" ")) {
            puntaje += 10;
            System.out.println("-> Texto largo sin espacios (+10)");
        }

        if (patronUrl.matcher(descripcion).find()) {
            puntaje += 10;
            System.out.println("-> URL detectada (+10)");
        }

        if (esMayoriaMayusculas(descripcion)) {
            puntaje += 5;
            System.out.println("-> Mayúsculas excesivas (+10)");
        }

        if (patronCaracteresRepetidos.matcher(descripcion).find()) {
            puntaje += 5;
            System.out.println("-> Caracteres repetidos (+5)");
        }

        if (contienePalabrasSospechosas(descripcion)) {
            puntaje += 10;
            System.out.println("-> Palabra prohibida detectada (+10)");
        }
        System.out.println("Puntaje de Spam calculado: " + puntaje);
        return puntaje >= UMBRAL_SPAM;
    }

    private boolean esMayoriaMayusculas(String texto) {
        long mayusculas = texto.chars().filter(Character::isUpperCase).count();
        long letras = texto.chars().filter(Character::isLetter).count();
        return letras > 0 && mayusculas > (letras * 0.6);
    }

    private boolean contienePalabrasSospechosas(String texto) {
        String textoLower = texto.toLowerCase();
        String[] palabrasProhibidas = {
                "oferta", "gratis", "ganaste", "premio", "dinero", "click", "casino", "bitcoin"
        };

        for (String palabra : palabrasProhibidas) {
            if (textoLower.contains(palabra)) return true;
        }
        return false;
    }
}

