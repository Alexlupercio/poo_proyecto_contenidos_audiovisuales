package uni1a.service;

import uni1a.Documental;
import uni1a.repository.DocumentalRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DocumentalService {

    private final DocumentalRepository repo;
    private final List<Documental> documentales = new ArrayList<>();

    public DocumentalService(DocumentalRepository repo) {
        this.repo = repo;
    }

    public void cargarDocumentales() {
        documentales.clear();
        try {
            documentales.addAll(repo.cargarTodos());
        } catch (Exception e) {
            System.out.println("No se pudieron cargar los documentales.");
        }
    }

    public List<Documental> obtenerDocumentales() {
        return Collections.unmodifiableList(documentales);
    }

    public void agregarDocumental(Documental d) {
        documentales.add(d);
    }

    public void guardarDocumentales() {
        try {
            repo.guardarTodos(documentales);
            System.out.println("Documentales guardados en CSV.");
        } catch (Exception e) {
            System.out.println("Error al guardar los documentales en CSV.");
        }
    }
}
