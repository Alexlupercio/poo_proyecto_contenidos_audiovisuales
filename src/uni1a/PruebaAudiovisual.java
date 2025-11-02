package uni1a;

// Clase principal para probar todo el sistema de contenidos audiovisuales
public class PruebaAudiovisual {

    public static void main(String[] args) {

        System.out.println("=== PRUEBA DE PROYECTO AUDIOVISUAL ===\n");

        // ==========================
        // Película
        // ==========================
        Pelicula pelicula1 = new Pelicula("Inception", 148, "Ciencia ficción", "Warner Bros");
        Actor actor1 = new Actor("Leonardo DiCaprio", "Estadounidense", 1974);
        pelicula1.agregarActor(actor1);
        System.out.println("Película registrada:");
        pelicula1.mostrarDetalles();

        // ==========================
        // Serie de TV
        // ==========================
        SerieDeTV serie1 = new SerieDeTV("Breaking Bad", 47, "Drama", 5);
        serie1.crearTemporada(1);
        serie1.crearTemporada(2);
        System.out.println("Serie registrada:");
        serie1.mostrarDetalles();

        // ==========================
        // Documental
        // ==========================
        Documental doc1 = new Documental("Nuestro Planeta", 50, "Naturaleza", "Ecosistemas");
        Investigador inv1 = new Investigador("David Attenborough", "Biólogo", "BBC");
        doc1.agregarInvestigador(inv1);
        System.out.println("Documental registrado:");
        doc1.mostrarDetalles();

        // ==========================
        // Podcast
        // ==========================
        Podcast podcast1 = new Podcast("La Ciencia del Futuro", 60, "Educativo", "Ana Torres", 25);
        System.out.println("Podcast registrado:");
        podcast1.mostrarDetalles();

        // ==========================
        // Videojuego
        // ==========================
        VideoJuego game1 = new VideoJuego("The Legend of Zelda: Tears of the Kingdom", 1200, "Aventura", "Nintendo", "Switch");
        System.out.println("Videojuego registrado:");
        game1.mostrarDetalles();

        System.out.println("=== FIN DE LA PRUEBA ===");
    }
}
