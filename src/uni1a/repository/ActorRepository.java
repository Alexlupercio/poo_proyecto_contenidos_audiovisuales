package uni1a.repository;

import uni1a.Actor;
import java.io.IOException;
import java.util.List;

public interface ActorRepository {

    List<Actor> cargarTodos() throws IOException;

    void guardarTodos(List<Actor> actores) throws IOException;
}
