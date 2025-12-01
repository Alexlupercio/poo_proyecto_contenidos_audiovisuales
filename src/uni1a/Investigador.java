package uni1a;

public class Investigador {

    private String nombre;
    private String area;

    public Investigador(String nombre, String area) {
        this.nombre = nombre;
        this.area = area;
    }

    public String getNombre() {
        return nombre;
    }

    public String getArea() {
        return area;
    }

    
    public String toString() {
        return nombre + " - Área: " + area;
    }
}
