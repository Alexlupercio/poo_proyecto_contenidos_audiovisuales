# Sistema de Contenido Audiovisual (Java MVC)

## Funcionalidades implementadas
- Gestión de Películas, Series de TV, Documentales, Actores, Temporadas e Investigadores.
- Persistencia de datos mediante archivos CSV ubicados en la carpeta `data/`.
- Validaciones estrictas para impedir avanzar con campos vacíos, duración no positiva o duplicados.
- Arquitectura separada usando el patrón MVC.
- Aplicación de principios SOLID (SRP, OCP, DIP, ISP, LSP).
- Pruebas unitarias desarrolladas con JUnit 5 cubriendo tanto casos normales como límites.

## Cómo ejecutar el proyecto (Eclipse IDE)
1. Abrir el proyecto en Eclipse.
2. Clic derecho a `Main.java` → `Run As` → `Java Application`.

## Cómo ejecutar las pruebas unitarias
1. Ir a la carpeta `test/`.
2. Buscar `ContenidoServiceTest.java`.
3. Clic derecho → `Run As` → `JUnit Test`.

## Autor
Alex Sebastián Lupercio Calderón  
Estudiante de Ingeniería de Software  
Universidad Politécnica Salesiana – POOTarea 4  
Noviembre 2025

```mermaid
classDiagram
    class ContenidoAudiovisual {
        - int id
        - String titulo
        - int duracionMinutos
        - String genero
        + void mostrarDetalles()
    }

    class Pelicula {
        - String estudio
        - List<Actor> elenco
        + void agregarActor(Actor actor)
        + List<Actor> getElenco()
    }

    class SerieDeTV {
        - List<Temporada> temporadas
        + void agregarTemporada(Temporada t)
        + List<Temporada> getTemporadas()
    }

    class Podcast {
        - String temaPrincipal
    }

    class VideoJuego {
        - String plataforma
    }

    class Documental {
        - String tema
        - List<Investigador> investigadores
        + void agregarInvestigador(Investigador i)
        + List<Investigador> getInvestigadores()
    }

    class Actor {
        - String nombre
        - int edad
    }

    class Temporada {
        - int numeroTemporada
        - List<ContenidoAudiovisual> episodios
        + void agregarEpisodio(ContenidoAudiovisual c)
        + List<ContenidoAudiovisual> getEpisodios()
    }

    class Investigador {
        - String nombre
        - String area
    }

    ContenidoAudiovisual <|-- Pelicula
    ContenidoAudiovisual <|-- SerieDeTV
    ContenidoAudiovisual <|-- Podcast
    ContenidoAudiovisual <|-- VideoJuego
    ContenidoAudiovisual <|-- Documental

    Pelicula "1" o-- "*" Actor : elenco
    SerieDeTV "1" o-- "*" Temporada : temporadas
    Temporada "1" o-- "*" ContenidoAudiovisual : episodios
    Documental "1" o-- "*" Investigador : investigadores
