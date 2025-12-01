package uni1a.service;

import org.junit.jupiter.api.Test;
import uni1a.Pelicula;
import uni1a.repository.PeliculaRepository;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para ContenidoService.
 */
class ContenidoServiceTest {

    /**
     * Repositorio en memoria para pruebas (no usa archivos CSV).
     */
    private static class InMemoryRepo implements PeliculaRepository {
        private final List<Pelicula> almacen = new ArrayList<>();

        @Override
        public List<Pelicula> cargarTodas() {
            // devolvemos una copia para no exponer la lista interna
            return new ArrayList<>(almacen);
        }

        @Override
        public void guardarTodas(List<Pelicula> pelis) {
            almacen.clear();
            almacen.addAll(pelis);
        }
    }

    /**
     * Crea un ContenidoService usando el repositorio en memoria.
     */
    private ContenidoService crearService() {
        var repo = new InMemoryRepo();
        return new ContenidoService(repo);
    }

    // 1) Caso normal: película válida
    @Test
    void agregarPelicula_valida_deberiaAgregar() {
        var service = crearService();
        service.cargarPeliculas(); // lista vacía al inicio

        Pelicula p = new Pelicula("Interstellar", 169, "SciFi", "Paramount");

        boolean ok = service.agregarPelicula(p);

        assertTrue(ok);
        assertEquals(1, service.obtenerPeliculas().size());
        assertEquals("Interstellar", service.obtenerPeliculas().get(0).getTitulo());
    }

    // 2) Caso excepcional: título vacío
    @Test
    void agregarPelicula_tituloVacio_deberiaRechazar() {
        var service = crearService();
        service.cargarPeliculas();

        Pelicula p = new Pelicula("   ", 120, "accion", "Marvel");

        boolean ok = service.agregarPelicula(p);

        assertFalse(ok);
        assertEquals(0, service.obtenerPeliculas().size());
    }

    // 3) Caso excepcional: duración inválida (<= 0)
    @Test
    void agregarPelicula_duracionInvalida_deberiaRechazar() {
        var service = crearService();
        service.cargarPeliculas();

        Pelicula p = new Pelicula("Matrix", -10, "accion", "Warner Bros");

        boolean ok = service.agregarPelicula(p);

        assertFalse(ok);
        assertEquals(0, service.obtenerPeliculas().size());
    }

    // 4) Caso límite: título repetido
    @Test
    void agregarPelicula_tituloRepetido_deberiaRechazar() {
        var service = crearService();
        service.cargarPeliculas();

        // primera vez: debe agregarse
        Pelicula p1 = new Pelicula("Inception", 120, "SciFi", "Warner Bros");
        boolean ok1 = service.agregarPelicula(p1);
        assertTrue(ok1);
        assertEquals(1, service.obtenerPeliculas().size());

        // segunda con el mismo título: debe ser rechazada
        Pelicula p2 = new Pelicula("Inception", 150, "Drama", "Otro Estudio");
        boolean ok2 = service.agregarPelicula(p2);

        assertFalse(ok2);
        assertEquals(1, service.obtenerPeliculas().size());
    }

    // 5) Casos excepcionales: género y estudio vacíos
    @Test
    void agregarPelicula_generoYEstudioVacios_deberiaRechazar() {
        var service = crearService();
        service.cargarPeliculas();

        // Género vacío
        Pelicula pGeneroVacio = new Pelicula("Pelicula sin genero", 100, "   ", "Marvel");
        boolean okGenero = service.agregarPelicula(pGeneroVacio);
        assertFalse(okGenero);
        assertEquals(0, service.obtenerPeliculas().size());

        // Estudio vacío
        Pelicula pEstudioVacio = new Pelicula("Pelicula sin estudio", 90, "accion", "   ");
        boolean okEstudio = service.agregarPelicula(pEstudioVacio);
        assertFalse(okEstudio);
        assertEquals(0, service.obtenerPeliculas().size());
    }
}
