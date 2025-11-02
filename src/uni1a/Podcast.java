package uni1a;

// Clase Podcast que hereda de ContenidoAudiovisual
// Representa un tipo de contenido que se publica en formato de audio
public class Podcast extends ContenidoAudiovisual {

    // Atributos propios del podcast
    private String presentador;
    private int numeroEpisodios;

    // Constructor con parámetros
    public Podcast(String titulo, int duracionEnMinutos, String genero, String presentador, int numeroEpisodios) {
        super(titulo, duracionEnMinutos, genero);
        this.presentador = presentador;
        this.numeroEpisodios = numeroEpisodios;
    }

    // Getters y setters (para acceder y modificar los datos del podcast)
    public String getPresentador() {
        return presentador;
    }

    public void setPresentador(String presentador) {
        this.presentador = presentador;
    }

    public int getNumeroEpisodios() {
        return numeroEpisodios;
    }

    public void setNumeroEpisodios(int numeroEpisodios) {
        this.numeroEpisodios = numeroEpisodios;
    }

    // Método para mostrar los detalles del podcast en consola
    @Override
    public void mostrarDetalles() {
        System.out.println("===== PODCAST =====");
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración: " + getDuracionEnMinutos() + " min");
        System.out.println("Género: " + getGenero());
        System.out.println("Presentador: " + presentador);
        System.out.println("Cantidad de episodios: " + numeroEpisodios);
        System.out.println("------------------------------");
        System.out.println();
    }
}
