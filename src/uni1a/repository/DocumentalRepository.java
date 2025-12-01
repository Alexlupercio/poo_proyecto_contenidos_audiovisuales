package uni1a.repository;

import uni1a.Documental;
import java.io.IOException;
import java.util.List;

public interface DocumentalRepository {
    List<Documental> cargarTodos() throws IOException;
    void guardarTodos(List<Documental> documentales) throws IOException;
}
