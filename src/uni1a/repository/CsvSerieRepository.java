package uni1a.repository;

import uni1a.SerieDeTV;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvSerieRepository {

    private final Path ruta;

    public CsvSerieRepository(Path ruta) {
        this.ruta = ruta;
    }

    // Lee todas las series desde series.csv
    public List<SerieDeTV> cargarTodas() throws IOException {
        List<SerieDeTV> lista = new ArrayList<>();

        File file = ruta.toFile();
        if (!file.exists()) {
            return lista; // no hay archivo todavía → lista vacía
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.isBlank()) continue;

                // Formato: titulo;duracion;genero;temporadas
                String[] partes = linea.split(";");
                if (partes.length < 4) continue;

                String titulo = partes[0];
                int duracion = Integer.parseInt(partes[1]);
                String genero = partes[2];
                int temporadas = Integer.parseInt(partes[3]);

                SerieDeTV serie = new SerieDeTV(titulo, duracion, genero, temporadas);
                lista.add(serie);
            }
        }

        return lista;
    }

    // Guarda todas las series en series.csv
    public void guardarTodas(List<SerieDeTV> series) throws IOException {
        if (series == null) return;

        File file = ruta.toFile();
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (SerieDeTV s : series) {
                String linea = String.join(";",
                        s.getTitulo(),
                        String.valueOf(s.getDuracionEnMinutos()),
                        s.getGenero(),
                        String.valueOf(s.getTemporadas())
                );
                bw.write(linea);
                bw.newLine();
            }
        }
    }
}
