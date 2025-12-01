package uni1a;

public class Actor {
    private String nombre;
    private String nacionalidad;
    private int anioNacimiento;

    public Actor(String nombre, String nacionalidad, int anioNacimiento) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.anioNacimiento = anioNacimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public int getAnioNacimiento() {
        return anioNacimiento;
    }

    public String toString() {
        return "Actor: " + nombre +
               " | Nacionalidad: " + nacionalidad +
               " | Nacimiento: " + anioNacimiento;
    }
}
