
package uni1a;

import java.util.ArrayList;
import java.util.List;

public class Documental extends ContenidoAudiovisual {
    private String tema;
    private List<Investigador> equipo = new ArrayList<>();

    public Documental(String titulo, int duracionEnMinutos, String genero, String tema) {
        super(titulo, duracionEnMinutos, genero);
        this.tema = tema;
    }
    public void agregarInvestigador(Investigador inv) {
    	equipo.add(inv);
    }
    public List<Investigador> getEquipo(){
    	return equipo;
    }
    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }
    
    
    public void mostrarDetalles() {
        System.out.println("Detalles del documental:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Tema: " + this.tema);
        System.out.println("Investigadores asociados:");

        if (equipo.isEmpty()) {
            System.out.println("  (sin investigadores asociados desde archivo)");
        } else {
            for (Investigador i : equipo) {
                System.out.println(" - " + i);
            }
        }
        System.out.println();
    }
}