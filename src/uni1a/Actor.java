package uni1a;

public class Actor {
    private String nombre;
    private String nacionalidad;
    private int anioNacimiento;

    // Constructor
    public Actor(String nombre, String nacionalidad, int anioNacimiento) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.anioNacimiento = anioNacimiento;
    }

    // Métodos de acceso
    public String getNombre() {
        return nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public int getAnioNacimiento() {
        return anioNacimiento;
    }

    // Método para mostrar la información del actor de forma legible
    @Override
    public String toString() {
        return nombre + " - " + nacionalidad + " (" + anioNacimiento + ")";
    }
}
