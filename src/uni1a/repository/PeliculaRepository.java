package uni1a.repository;

import uni1a.Pelicula;
import java.io.IOException;
import java.util.List;


public interface PeliculaRepository extends Repository<Pelicula> {

    List<Pelicula> cargarTodas() throws IOException;

    
    void guardarTodas(List<Pelicula> peliculas) throws IOException;

   
}
