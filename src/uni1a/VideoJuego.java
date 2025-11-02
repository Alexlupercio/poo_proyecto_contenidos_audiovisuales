package uni1a;

// Clase VideoJuego que hereda de ContenidoAudiovisual
// Representa un videojuego como parte del contenido audiovisual
public class VideoJuego extends ContenidoAudiovisual {

    // Atributos propios del videojuego
    private String desarrollador;
    private String plataforma;

    // Constructor con parámetros
    public VideoJuego(String titulo, int duracionEnMinutos, String genero, String desarrollador, String plataforma) {
        super(titulo, duracionEnMinutos, genero);
        this.desarrollador = desarrollador;
        this.plataforma = plataforma;
    }

    // Getters y setters para los atributos del videojuego
    public String getDesarrollador() {
        return desarrollador;
    }

    public void setDesarrollador(String desarrollador) {
        this.desarrollador = desarrollador;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    // Método para mostrar la información del videojuego
    @Override
    public void mostrarDetalles() {
        System.out.println("===== VIDEOJUEGO =====");
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración estimada: " + getDuracionEnMinutos() + " min");
        System.out.println("Género: " + getGenero());
        System.out.println("Desarrollador: " + desarrollador);
        System.out.println("Plataforma: " + plataforma);
        System.out.println("------------------------------");
        System.out.println();
    }
}
