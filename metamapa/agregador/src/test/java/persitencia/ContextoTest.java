package persitencia;

import modelo.Colecciones.Categoria;
import modelo.Colecciones.Hecho;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.time.LocalDate;

public class ContextoTest {

    private EntityManagerFactory emf;
    private EntityManager em;

    @BeforeEach
    public void init() {
        // Usamos la unidad de persistencia "test-pu"
        this.emf = Persistence.createEntityManagerFactory("test-pu");
        this.em = this.emf.createEntityManager();
    }

    @AfterEach
    public void close() {
        if (em != null && em.isOpen()) em.close();
        if (emf != null && emf.isOpen()) emf.close();
    }

    @Test
    @DisplayName("Debe poder persistir y recuperar un Hecho y su Categoría")
    public void testPersistirHecho() {
        // 1. Crear objetos
        Categoria categoria = new Categoria("Inundación");
        Hecho hecho = new Hecho();
        hecho.setTitulo("Inundación Test");
        hecho.setDescripcion("Prueba de persistencia");
        hecho.setCategoria(categoria);
        hecho.setFechaHecho(LocalDate.now());

        // 2. Persistir (Guardar)
        em.getTransaction().begin();
        em.persist(categoria);
        em.persist(hecho);
        em.getTransaction().commit();

        // 3. Limpiar caché para obligar a Hibernate a ir a la DB
        em.clear();

        // 4. Recuperar
        Hecho hechoRecuperado = em.find(Hecho.class, hecho.getId());

        // 5. Validar
        Assertions.assertNotNull(hechoRecuperado, "El hecho debería existir en la DB");
        Assertions.assertEquals("Inundación Test", hechoRecuperado.getTitulo());
        Assertions.assertEquals("Inundación", hechoRecuperado.getCategoria().getNombre());
    }
}