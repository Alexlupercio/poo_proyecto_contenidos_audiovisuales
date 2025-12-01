package uni1a.controller;

import uni1a.Pelicula;
import uni1a.service.ContenidoService;
import uni1a.view.ConsoleView;

public class ContenidoController {

    private final ContenidoService service;
    private final ConsoleView view;

    public ContenidoController(ContenidoService service, ConsoleView view) {
        this.service = service;
        this.view = view;
    }

    public void iniciar() {
        cargarDatosIniciales();

        boolean salir = false;
        while (!salir) {
            view.mostrarMenu();
            int opcion = view.leerOpcion();
            salir = procesarOpcion(opcion);
        }

        guardarAntesDeSalir();
    }

    // ================= MÉTODOS PRIVADOS =================

    private void cargarDatosIniciales() {
        service.cargarPeliculas();
    }

    private boolean procesarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> listarPeliculas();
            case 2 -> agregarPelicula();
            case 3 -> guardarPeliculas();
            case 0 -> {
                view.mostrarMensaje("👋 Saliendo del sistema...");
                return true;
            }
            default -> view.mostrarMensaje("⚠️ Opción no válida.");
        }
        return false;
    }

    private void listarPeliculas() {
        view.mostrarPeliculas(service.obtenerPeliculas());
    }

    private void agregarPelicula() {
        Pelicula p = view.leerPelicula();
        boolean ok = service.agregarPelicula(p);

        if (ok) {
            view.mostrarMensaje("✅ Película agregada correctamente.");
        } else {
            view.mostrarMensaje("❌ No se pudo agregar la película (datos inválidos o título repetido).");
        }
    }

    private void guardarPeliculas() {
        service.guardarPeliculas();
        view.mostrarMensaje("💾 Películas guardadas en archivo.");
    }

    private void guardarAntesDeSalir() {
        // Guardado automático al salir, por si el usuario se olvida de la opción 3
        service.guardarPeliculas();
        view.mostrarMensaje("💾 Cambios guardados antes de salir.");
    }
}
