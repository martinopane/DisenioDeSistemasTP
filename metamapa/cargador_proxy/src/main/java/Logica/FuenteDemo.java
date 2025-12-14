package Logica;

import Modelo.Hecho;
import Modelo.Persona;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class FuenteDemo implements TipoIntegracion {


    @Override
    public ArrayList<Hecho> importarHechos(String link) {
        ArrayList<Hecho> hechosTraducidos = new ArrayList<>();
        Conexion conexionFicticia = new Conexion();

        URL url;
        try {
            url = new URL(link);
        } catch (MalformedURLException e) {
            throw new RuntimeException("URL de FuenteDemo inválida", e);
        }


        Map<String, Object> hechoExterno;
        while ((hechoExterno = conexionFicticia.siguienteHecho(url, LocalDateTime.now())) != null) {


            Hecho hecho = traducirHecho(hechoExterno);
            hechosTraducidos.add(hecho);
        }

        return hechosTraducidos;
    }


    private Hecho traducirHecho(Map<String, Object> map) {
        Hecho hecho = new Hecho();
        hecho.setTitulo((String) map.get("titulo_ext"));
        hecho.setDescripcion((String) map.get("desc"));


        hecho.setFechaHecho((LocalDate) map.get("fecha_suceso"));
        hecho.setFechaCarga(LocalDate.now());


        hecho.setLatitud((Double) map.get("lat"));
        hecho.setLongitud((Double) map.get("lon"));

        if (map.containsKey("contribuyente_nombre")) {
            Persona p = new Persona();
            p.setNombre((String) map.get("contribuyente_nombre"));
            p.setApellido((String) map.get("contribuyente_apellido"));
            hecho.setContribuyente(p);
            hecho.setAnonimo(false);
        } else {
            hecho.setAnonimo(true);
        }

        return hecho;
    }



    class Conexion {
        private int contador = 0;

        public Map<String, Object> siguienteHecho(URL url, LocalDateTime fechaUltimaConsulta) {
            contador++;

            if (contador == 1) {
                // Hecho 1 (con contribuyente)
                Map<String, Object> hecho1 = new HashMap<>();
                hecho1.put("titulo_ext", "Incendio simulado (Fuente Demo)");
                hecho1.put("desc", "Un incendio ficticio ocurrido en la simulación.");
                hecho1.put("fecha_suceso", LocalDate.of(2025, 1, 15));
                hecho1.put("lat", -34.58);
                hecho1.put("lon", -58.45);
                hecho1.put("contribuyente_nombre", "Juan");
                hecho1.put("contribuyente_apellido", "Simulacro");
                return hecho1;
            }

            if (contador == 2) {
                // Hecho 2 (anónimo)
                Map<String, Object> hecho2 = new HashMap<>();
                hecho2.put("titulo_ext", "Derrame químico (Fuente Demo)");
                hecho2.put("desc", "Simulación de derrame en la URL: " + url.toString());
                hecho2.put("fecha_suceso", LocalDate.of(2025, 2, 20));
                hecho2.put("lat", -34.60);
                hecho2.put("lon", -58.40);
                return hecho2;
            }


            return null;
        }
    }
}