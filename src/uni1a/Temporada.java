package uni1a;

import java.util.ArrayList;
import java.util.List;

public class Temporada {
    private int numero;
    private List<String> episodios;

    public Temporada(int numero) {
        this.numero = numero;
        this.episodios = new ArrayList<>();
    }

    public void agregarEpisodio(String titulo) {
        episodios.add(titulo);
    }

    public int getNumero() {
        return numero;
    }

    public List<String> getEpisodios() {
        return episodios;
    }

   
    public String toString() {
        return "Temporada " + numero + ": " + episodios;
    }
}
