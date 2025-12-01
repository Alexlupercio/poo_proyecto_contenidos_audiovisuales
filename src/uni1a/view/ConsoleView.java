package uni1a.view;

import uni1a.Pelicula;

import java.util.List;
import java.util.Scanner;

public class ConsoleView {

    private final Scanner scanner = new Scanner(System.in);

    public void mostrarMenu() {
        System.out.println("=== Sistema Contenido Audiovisual ===");
        System.out.println("1. Listar películas");
        System.out.println("2. Agregar película");
        System.out.println("3. Guardar películas");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
    }

    public int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public Pelicula leerPelicula() {
        System.out.println("--- Nueva Película ---");

        String titulo;
        do {
            System.out.print("Título: ");
            titulo = scanner.nextLine().trim();
            if (titulo.isEmpty()) {
                System.out.println("⚠️ El título no puede estar vacío.");
            }
        } while (titulo.isEmpty());

        // DURACIÓN (entero > 0)
        int duracion = 0;
        while (duracion <= 0) {
            System.out.print("Duración (minutos): ");
            String linea = scanner.nextLine().trim();
            try {
                duracion = Integer.parseInt(linea);
                if (duracion <= 0) {
                    System.out.println("⚠️ La duración debe ser mayor que 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Ingresa un número entero válido.");
            }
        }

        System.out.print("Género: ");
        String genero = scanner.nextLine();

        System.out.print("Estudio: ");
        String estudio = scanner.nextLine();

        return new Pelicula(titulo, duracion, genero, estudio);
    }

    public void mostrarPeliculas(List<Pelicula> peliculas) {
        if (peliculas.isEmpty()) {
            System.out.println("No hay películas registradas.");
        } else {
            System.out.println("--- Películas ---");
            for (Pelicula p : peliculas) {
                p.mostrarDetalles();
            }
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
