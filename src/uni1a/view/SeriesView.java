package uni1a.view;

import uni1a.SerieDeTV;
import java.util.List;

public class SeriesView {
    public void mostrarSeries(List<SerieDeTV> series) {
        System.out.println("--- Series Registradas ---");
        if (series.isEmpty()) {
            System.out.println("No hay series guardadas aún.");
        } else {
            for (SerieDeTV s : series) {
                System.out.println(s.getTitulo() + " (Temporadas: " + s.getTemporadas() + ")");
            }
        }
        System.out.println();
    }
}
