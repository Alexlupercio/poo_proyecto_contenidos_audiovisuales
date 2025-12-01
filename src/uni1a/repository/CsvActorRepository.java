package uni1a.repository;

import uni1a.Actor;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvActorRepository implements ActorRepository {

    private final Path ruta;

    public CsvActorRepository(Path ruta) {
        this.ruta = ruta;
    }

    @Override
    public List<Actor> cargarTodos() throws IOException {
        List<Actor> lista = new ArrayList<>();
        File file = ruta.toFile();
        if (!file.exists()) {
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";");
                // nombre;nacionalidad;anio
                if (partes.length == 3) {
                    String nombre = partes[0].trim();
                    String nac = partes[1].trim();
                    int anio = Integer.parseInt(partes[2].trim());
                    lista.add(new Actor(nombre, nac, anio));
                }
            }
        }
        return lista;
    }

    @Override
    public void guardarTodos(List<Actor> actores) throws IOException {
        Files.createDirectories(ruta.getParent());
        try (PrintWriter pw = new PrintWriter(new FileWriter(ruta.toFile()))) {
            for (Actor a : actores) {
                pw.println(
                        a.getNombre() + ";" +
                        a.getNacionalidad() + ";" +
                        a.getAnioNacimiento()
                );
            }
        }
    }
}
