package uni1a.service;

import uni1a.Actor;
import uni1a.repository.ActorRepository;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ActorService {

    private final ActorRepository actorRepository;
    private final List<Actor> actores = new ArrayList<>();

    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    public void cargarActores() {
        try {
            actores.clear();
            actores.addAll(actorRepository.cargarTodos());
        } catch (IOException e) {
            System.out.println("❌ Error al leer el archivo de actores.");
        }
    }

    public List<Actor> obtenerActores() {
        return Collections.unmodifiableList(actores);
    }

    public void agregarActor(Actor actor) {
        actores.add(actor);
    }

    public void guardarActores() {
        try {
            actorRepository.guardarTodos(actores);
            System.out.println("✅ Actores guardados correctamente en CSV.");
        } catch (IOException e) {
            System.out.println("❌ Error al guardar los actores en CSV.");
        }
    }
}
