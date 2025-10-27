package modelo.Agregador;

import jakarta.persistence.EntityManager;
import modelo.Colecciones.Hecho;
import modelo.Normalizacion.Normalizador;
import modelo.Normalizacion.NormalizarCategoria;
import modelo.Normalizacion.NormalizarFecha;
import persistencia.JPAUtil;
import persistencia.RepositorioCategorias;
import persistencia.RepositorioHechos;
import java.util.ArrayList;
import java.util.List;

public class TareasDeCarga {

    public static void ejecutarCargaEstatica() {
        System.out.println("Iniciando tarea de carga desde el servicio estático...");
        EntityManager em = null;
        try {
            em = JPAUtil.getEntityManager();

            RepositorioHechos repoHechos = new RepositorioHechos(em);
            RepositorioCategorias repoCategorias = new RepositorioCategorias(em);


            List<Normalizador> normalizadores = new ArrayList<>();
            normalizadores.add(new NormalizarCategoria(repoCategorias));
            normalizadores.add(new NormalizarFecha());
            // TODO: Añadir NormalizarUbicacion

        ConexionCargadores conexion = new ConexionCargadores();

        // 1. Obtiene los hechos del servicio estático
        ArrayList<Hecho> hechosExternos = conexion.obtenerHechosEstatica();
        int hechosNuevos = 0;
        em.getTransaction().begin();

        for (Hecho hechoExterno : hechosExternos) {
            // Evita guardar hechos si ya existe uno con el mismo título
            if (!repoHechos.existeHechoConTitulo(hechoExterno.getTitulo())) {

                for (Normalizador normalizador : normalizadores) {
                    normalizador.normalizar(hechoExterno);
                }

                repoHechos.save(hechoExterno);
                hechosNuevos++;
            }
        }
        em.getTransaction().commit();
        System.out.println("Tarea de carga finalizada. Hechos nuevos guardados: " + hechosNuevos + " de " + hechosExternos.size() + " recibidos.");
    } catch (Exception e) {
            System.err.println("Error en la carga estática: " + e.getMessage());
            e.printStackTrace();
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        } finally {
            if (em != null) {
                em.close(); //
            }
} }}