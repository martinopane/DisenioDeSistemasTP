package Logica;

import Modelo.Hecho;
import kong.unirest.Unirest;
import kong.unirest.GenericType;

import java.util.ArrayList;
import java.util.List;

public class FuenteMetaMapa implements TipoIntegracion {


    @Override
    public ArrayList<Hecho> importarHechos(String link) {
        try {
            // 1. Hacer la llamada GET a la API externa
            List<Hecho> hechosExternos = Unirest.get(link)
                    .asObject(new GenericType<List<Hecho>>(){})
                    .ifFailure(response -> {
                        System.err.println("Error al conectar con API MetaMapa: " + response.getStatusText());
                        response.getParsingError().ifPresent(Exception::printStackTrace);
                    })
                    .getBody();

            if (hechosExternos != null) {
                // 2. "Traducir" los hechos

                return new ArrayList<>(hechosExternos);
            }

        } catch (Exception e) {
            System.err.println("Excepción al importar de FuenteMetaMapa: " + link);
            e.printStackTrace();
        }

        return new ArrayList<>();
    }
}