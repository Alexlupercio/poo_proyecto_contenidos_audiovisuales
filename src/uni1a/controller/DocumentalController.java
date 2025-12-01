package uni1a.controller;

import uni1a.Documental;
import uni1a.service.DocumentalService;
import uni1a.view.DocumentalView;

public class DocumentalController {

    private final DocumentalService service;
    private final DocumentalView view;

    public DocumentalController(DocumentalService service, DocumentalView view) {
        this.service = service;
        this.view = view;
    }

    public void iniciar() {
        service.cargarDocumentales();
        boolean salir = false;

        while (!salir) {
            view.mostrarMenu();
            int op = view.leerOpcion();

            switch (op) {
                case 1 -> view.mostrarDocumentales(service.obtenerDocumentales());
                case 2 -> {
                    Documental d = view.leerDocumental();
                    service.agregarDocumental(d);
                    view.mostrarMensaje("Documental agregado.");
                }
                case 3 -> service.guardarDocumentales();
                case 0 -> salir = true;
                default -> view.mostrarMensaje("Opción no válida.");
            }
        }
    }
}
