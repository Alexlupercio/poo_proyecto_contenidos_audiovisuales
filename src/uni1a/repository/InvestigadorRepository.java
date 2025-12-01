package uni1a.repository;

import uni1a.Investigador;

import java.io.IOException;
import java.util.List;

public interface InvestigadorRepository {

    List<Investigador> cargarTodos() throws IOException;
}
