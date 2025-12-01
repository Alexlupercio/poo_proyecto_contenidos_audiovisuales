package uni1a.repository;

import uni1a.Investigador;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvInvestigadorRepository implements InvestigadorRepository {

    private final Path ruta;

    public CsvInvestigadorRepository(Path ruta) {
        this.ruta = ruta;
    }

    @Override
    public List<Investigador> cargarTodos() throws IOException {
        List<Investigador> lista = new ArrayList<>();
        File file = ruta.toFile();
        if (!file.exists()) return lista;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";");
                if (partes.length == 2) {
                    String nombre = partes[0];
                    String area = partes[1];
                    lista.add(new Investigador(nombre, area));
                }
            }
        }
        return lista;
    }
}
