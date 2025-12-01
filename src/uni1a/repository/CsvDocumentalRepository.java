package uni1a.repository;

import uni1a.Documental;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvDocumentalRepository implements DocumentalRepository {

    private final Path ruta;

    public CsvDocumentalRepository(Path ruta) {
        this.ruta = ruta;
    }

    @Override
    public List<Documental> cargarTodos() throws IOException {
        List<Documental> lista = new ArrayList<>();

        // Si no existe el archivo, devolvemos lista vacía
        if (!Files.exists(ruta)) {
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(ruta.toFile()))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                // Formato: titulo;duracion;genero;tema
                String[] partes = linea.split(";");
                if (partes.length == 4) {
                    String titulo = partes[0].trim();
                    int duracion = Integer.parseInt(partes[1].trim());
                    String genero = partes[2].trim();
                    String tema = partes[3].trim();

                    Documental d = new Documental(titulo, duracion, genero, tema);
                    lista.add(d);
                }
            }
        }

        return lista;
    }

    @Override
    public void guardarTodos(List<Documental> documentales) throws IOException {
        // Asegurarnos de que existe la carpeta data/
        Files.createDirectories(ruta.getParent());

        try (PrintWriter pw = new PrintWriter(new FileWriter(ruta.toFile()))) {
            for (Documental d : documentales) {
                pw.println(
                        d.getTitulo() + ";" +
                        d.getDuracionEnMinutos() + ";" +
                        d.getGenero() + ";" +
                        d.getTema()
                );
            }
        }
    }
}
