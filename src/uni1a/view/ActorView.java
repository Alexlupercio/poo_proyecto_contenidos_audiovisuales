package uni1a.view;

import uni1a.Actor;
import java.util.List;
import java.util.Scanner;

public class ActorView {
    private final Scanner sc = new Scanner(System.in);

    public void mostrarMenu() {
        System.out.println("=== Actores ===");
        System.out.println("1. Listar actores");
        System.out.println("2. Agregar actor");
        System.out.println("3. Guardar actores");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
    }

    public int leerOpcion() {
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            return -1;
        }
    }

    public void mostrarActores(List<Actor> actores) {
        System.out.println("--- Actores Registrados ---");
        if (actores.isEmpty()) {
            System.out.println("No hay actores registrados.");
        } else {
            for (Actor a : actores) {
                System.out.println(a);
            }
        }
        System.out.println();
    }

    public Actor leerActor() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Nacionalidad: ");
        String nac = sc.nextLine();
        System.out.print("Año nacimiento: ");
        int anio = Integer.parseInt(sc.nextLine());
        return new Actor(nombre, nac, anio);
    }
}
