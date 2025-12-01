package uni1a.service;

import uni1a.Pelicula;
import uni1a.repository.PeliculaRepository;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ContenidoService {

    private final PeliculaRepository peliculaRepository;
    private final List<Pelicula> peliculas = new ArrayList<>();

    public ContenidoService(PeliculaRepository peliculaRepository) {
        this.peliculaRepository = peliculaRepository;
    }

    // ================== CARGA Y CONSULTA ==================

    public void cargarPeliculas() {
        try {
            peliculas.clear();
            peliculas.addAll(peliculaRepository.cargarTodas());
        } catch (IOException e) {
            System.out.println("❌ Error al leer el archivo de películas.");
        }
    }

    public List<Pelicula> obtenerPeliculas() {
        return Collections.unmodifiableList(peliculas);
    }

    public List<Pelicula> getListaPeliculasInterna() {
        return peliculas;
    }

    // ================== ALTA / VALIDACIÓN ==================

   
    public boolean agregarPelicula(Pelicula pelicula) {
        if (!esTituloValido(pelicula.getTitulo())) {
            return false;
        }
        if (!esDuracionValida(pelicula.getDuracionEnMinutos())) {
            return false;
        }
        if (!esTextoNoVacio(pelicula.getGenero(), "género")) {
            return false;
        }
        if (!esTextoNoVacio(pelicula.getEstudio(), "estudio")) {
            return false;
        }
        if (esTituloRepetido(pelicula.getTitulo())) {
            System.out.println("❌ Ya existe una película con ese título.");
            return false;
        }

        peliculas.add(pelicula);
        System.out.println("✅ Película agregada correctamente.");
        return true;
    }

    // ================== PERSISTENCIA ==================

    public void guardarPeliculas() {
        try {
            peliculaRepository.guardarTodas(peliculas);
            System.out.println("✅ Películas guardadas en CSV.");
        } catch (IOException e) {
            System.out.println("❌ Error al guardar en CSV.");
        }
    }

    // ================== MÉTODOS PRIVADOS DE VALIDACIÓN ==================

    private boolean esTituloValido(String titulo) {
        if (esTextoVacio(titulo)) {
            System.out.println("❌ El título no puede estar vacío.");
            return false;
        }
        return true;
    }

    private boolean esDuracionValida(int duracionEnMinutos) {
        if (duracionEnMinutos <= 0) {
            System.out.println("❌ La duración debe ser mayor a 0.");
            return false;
        }
        return true;
    }

    private boolean esTextoNoVacio(String valor, String nombreCampo) {
        if (esTextoVacio(valor)) {
            System.out.println("❌ El " + nombreCampo + " no puede estar vacío.");
            return false;
        }
        return true;
    }

    private boolean esTextoVacio(String valor) {
        return valor == null || valor.isBlank();
    }

    private boolean esTituloRepetido(String titulo) {
        return peliculas.stream()
                .anyMatch(p -> p.getTitulo().equalsIgnoreCase(titulo));
    }
}

