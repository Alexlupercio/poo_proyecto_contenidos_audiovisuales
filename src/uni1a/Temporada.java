package uni1a;

import java.util.ArrayList;
import java.util.List;

public class Temporada {
    private int numero;
    private List<String> episodios;

    // Constructor
    public Temporada(int numero) {
        this.numero = numero;
        this.episodios = new ArrayList<>();
    }

    // Agregar un nuevo episodio
    public void agregarEpisodio(String titulo) {
        episodios.add(titulo);
    }

    // Obtener información
    public int getNumero() {
        return numero;
    }

    public List<String> getEpisodios() {
        return episodios;
    }

    // Mostrar la temporada con sus episodios
    @Override
    public String toString() {
        return "Temporada " + numero + ": " + episodios;
    }
}
