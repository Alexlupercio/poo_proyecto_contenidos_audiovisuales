package uni1a;

import java.nio.file.Path;

import uni1a.controller.ContenidoController;
import uni1a.controller.DocumentalController;
import uni1a.controller.InvestigadorController;
import uni1a.controller.SeriesController;
import uni1a.repository.CsvActorRepository;
import uni1a.repository.CsvDocumentalRepository;
import uni1a.repository.CsvInvestigadorRepository;
import uni1a.repository.CsvPeliculaRepository;
import uni1a.repository.CsvSerieRepository;
import uni1a.service.ActorService;
import uni1a.service.ContenidoService;
import uni1a.service.DocumentalService;
import uni1a.view.ActorView;
import uni1a.view.ConsoleView;
import uni1a.view.DocumentalView;
import uni1a.view.InvestigadorView;
import uni1a.view.SeriesView;

public class Main {

    public static void main(String[] args) {
        var repo = new CsvPeliculaRepository(Path.of("data/peliculas.csv"));
        var service = new ContenidoService(repo);
        var view = new ConsoleView();
        var controller = new ContenidoController(service, view);
        
        var serieRepo = new CsvSerieRepository(Path.of("data/series.csv"));
        var seriesController = new SeriesController(serieRepo);
        var seriesView = new SeriesView();
        seriesView.mostrarSeries(seriesController.obtenerSeries());
        
        var actorRepo = new CsvActorRepository(Path.of("data/actores.csv"));
        var actorService = new ActorService(actorRepo);
        actorService.cargarActores();
        var actorView = new ActorView();
        actorView.mostrarActores(actorService.obtenerActores());
        
       
        var investigadorRepo = new CsvInvestigadorRepository(Path.of("data/investigadores.csv"));
        var investigadorController = new InvestigadorController(investigadorRepo);
        var investigadorView = new InvestigadorView();
        investigadorView.mostrarInvestigadores(investigadorController.obtenerInvestigadores());
        
     
        var docRepo = new CsvDocumentalRepository(Path.of("data/documentales.csv"));
        var docService = new DocumentalService(docRepo);
        var docView = new DocumentalView();
        var docController = new DocumentalController(docService, docView);

       
        docController.iniciar();

        


        controller.iniciar();
    }
}
