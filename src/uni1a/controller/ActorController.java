package uni1a.controller;

import uni1a.Actor;
import uni1a.service.ActorService;
import uni1a.view.ActorView;

public class ActorController {

    private final ActorService service;
    private final ActorView view;

    public ActorController(ActorService service, ActorView view) {
        this.service = service;
        this.view = view;
    }

    public void iniciar() {
        service.cargarActores();
        boolean salir = false;

        while (!salir) {
            view.mostrarMenu();
            int op = view.leerOpcion();

            switch (op) {
                case 1 -> view.mostrarActores(service.obtenerActores());
                case 2 -> {
                    Actor a = view.leerActor();
                    service.agregarActor(a);
                }
                case 3 -> service.guardarActores();
                case 0 -> salir = true;
                default -> System.out.println("Opción no válida.");
            }
        }
    }
}
