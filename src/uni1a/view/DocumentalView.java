package uni1a.view;

import uni1a.Documental;

import java.util.List;
import java.util.Scanner;

public class DocumentalView {

    private final Scanner sc = new Scanner(System.in);

    public void mostrarMenu() {
        System.out.println("\n=== MENÚ DOCUMENTALES ===");
        System.out.println("1. Listar documentales");
        System.out.println("2. Agregar documental");
        System.out.println("3. Guardar documentales");
        System.out.println("0. Volver");
        System.out.print("Opción: ");
    }

    public int leerOpcion() {
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            return -1;
        }
    }

    public void mostrarDocumentales(List<Documental> docs) {
        if (docs.isEmpty()) {
            System.out.println("No hay documentales registrados.");
        } else {
            System.out.println("\n--- DOCUMENTALES ---");
            for (Documental d : docs) {
                d.mostrarDetalles();
            }
        }
        System.out.println();
    }

    public Documental leerDocumental() {
        System.out.println("\n--- Nuevo Documental ---");

        String titulo;
        do {
            System.out.print("Título: ");
            titulo = sc.nextLine().trim();
            if (titulo.isEmpty()) {
                System.out.println("⚠️ El título no puede estar vacío.");
            }
        } while (titulo.isEmpty());

        int duracion = 0;
        while (duracion <= 0) {
            System.out.print("Duración (minutos): ");
            String linea = sc.nextLine().trim();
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
        String genero = sc.nextLine();

        System.out.print("Tema: ");
        String tema = sc.nextLine();

        return new Documental(titulo, duracion, genero, tema);
    }

    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }
}
