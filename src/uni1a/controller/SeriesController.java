package uni1a.controller;

import uni1a.SerieDeTV;
import uni1a.repository.CsvSerieRepository;
import java.io.IOException;
import java.util.List;

public class SeriesController {

    private final CsvSerieRepository serieRepository;

    public SeriesController(CsvSerieRepository serieRepository) {
        this.serieRepository = serieRepository;
    }

    public List<SerieDeTV> obtenerSeries() {
        try {
            return serieRepository.cargarTodas();
        } catch (IOException e) {
            System.out.println("Error al leer el CSV de series.");
            return List.of();
        }
    }
}
