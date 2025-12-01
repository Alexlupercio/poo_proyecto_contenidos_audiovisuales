package uni1a.repository;

import java.io.IOException;
import java.util.List;

/**
 * Interfaz genérica para repositorios.
 * @param <T> tipo de entidad que maneja el repositorio.
 */
public interface Repository<T> {

    /**
     * Carga todos los elementos desde la fuente de datos (por ejemplo, CSV).
     */
    List<T> cargarTodas() throws IOException;

    /**
     * Guarda todos los elementos en la fuente de datos.
     */
    void guardarTodas(List<T> elementos) throws IOException;
}
