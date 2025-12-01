package uni1a.controller;

import uni1a.Investigador;
import uni1a.repository.InvestigadorRepository;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class InvestigadorController {

    private final InvestigadorRepository repo;

    public InvestigadorController(InvestigadorRepository repo) {
        this.repo = repo;
    }

    public List<Investigador> obtenerInvestigadores() {
        try {
            return repo.cargarTodos();
        } catch (IOException e) {
            System.out.println("Error al leer investigadores desde CSV.");
            return Collections.emptyList();
        }
    }
}
