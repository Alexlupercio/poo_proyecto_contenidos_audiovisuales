/**
 * Class SerieDeTV
 */
package uni1a;

import java.util.ArrayList;
import java.util.List;

// Subclase SerieDeTV que extiende de ContenidoAudiovisual
public class SerieDeTV extends ContenidoAudiovisual {
    private int temporadas;
// composicion: la serie contiene sus propias temporadas
    private List<Temporada> listaTemporadas = new ArrayList<>();

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero, int temporadas) {
        super(titulo, duracionEnMinutos, genero);
        this.temporadas = temporadas;
    }
    
 // Crear y agregar una temporada nueva
    public Temporada crearTemporada(int numero) {
        Temporada nueva = new Temporada(numero);
        listaTemporadas.add(nueva);
        return nueva;
    }

    // Obtener la lista completa de temporadas
    public List<Temporada> getListaTemporadas() {
        return listaTemporadas;
    }
   

    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }
    
    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la serie de TV:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Temporadas declaradas: " + this.temporadas);
        System.out.println("Temporadas creadas: " + listaTemporadas.size());
        
        for (Temporada t : listaTemporadas) {
        	System.out.println(" - " + t);
        }
        System.out.println();
    }
}