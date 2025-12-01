package uni1a.repository;

import uni1a.Pelicula;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvPeliculaRepository implements PeliculaRepository {

    private final Path archivo;

    public CsvPeliculaRepository(Path archivo) {
        this.archivo = archivo;
    }

    @Override
    public List<Pelicula> cargarTodas() throws IOException {
        List<Pelicula> peliculas = new ArrayList<>();

        if (!Files.exists(archivo)) {
            return peliculas; // lista vacía
        }

        try (BufferedReader br = Files.newBufferedReader(archivo)) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.isBlank()) continue;
                // Formato: titulo;duracion;genero;estudio
                String[] partes = linea.split(";");
                if (partes.length < 4) continue;

                String titulo = partes[0];
                int duracion = Integer.parseInt(partes[1]);
                String genero = partes[2];
                String estudio = partes[3];

                Pelicula p = new Pelicula(titulo, duracion, genero, estudio);
                peliculas.add(p);
            }
        }
        return peliculas;
    }

    @Override
    public void guardarTodas(List<Pelicula> peliculas) throws IOException {
        Files.createDirectories(archivo.getParent());

        try (BufferedWriter bw = Files.newBufferedWriter(archivo)) {
            for (Pelicula p : peliculas) {
                String linea = String.join(";",
                        p.getTitulo(),
                        String.valueOf(p.getDuracionEnMinutos()),
                        p.getGenero(),
                        p.getEstudio()
                );
                bw.write(linea);
                bw.newLine();
            }
        }
    }
}
