package Logica;

import Modelo.Hecho;
import Persistencia.FuenteIntegrada;
import Persistencia.TipoFuente;

import java.util.ArrayList;
import java.util.List;

public class Cargador {


    private List<FuenteIntegrada> fuentes;


    public Cargador(List<FuenteIntegrada> fuentes) {
        if (fuentes == null) {
            this.fuentes = new ArrayList<>();
        } else {
            this.fuentes = fuentes;
        }
    }

    public List<Hecho> devolverHechos() {
        List<Hecho> hechosTotales = new ArrayList<>();

        for (FuenteIntegrada fuente : this.fuentes) {

            TipoIntegracion estrategia = crearEstrategia(fuente.getTipo());
            if (estrategia == null) continue;

            try {

                System.out.println("Importando hechos desde: " + fuente.getUrl());
                ArrayList<Hecho> hechosImportados = estrategia.importarHechos(fuente.getUrl());

                hechosTotales.addAll(hechosImportados);

            } catch (Exception e) {
                System.err.println("Error al importar desde la fuente: " + fuente.getUrl());
                e.printStackTrace();
            }
        }
        return hechosTotales;
    }

    /**
     * Factory Method para decidir qué "traductor" (estrategia) usar.
     */
    private TipoIntegracion crearEstrategia(TipoFuente tipo) {
        switch (tipo) {
            case METAMAPA:
                return new FuenteMetaMapa();
            case DEMO:
                return new FuenteDemo();
            default:
                System.err.println("Tipo de fuente no soportado: " + tipo);
                return null;
        }
    }
}