package uni1a.view;

import uni1a.Investigador;

import java.util.List;

public class InvestigadorView {

    public void mostrarInvestigadores(List<Investigador> investigadores) {
        System.out.println();
        System.out.println("--- Investigadores Registrados ---");
        if (investigadores.isEmpty()) {
            System.out.println("No hay investigadores registrados.");
        } else {
            for (Investigador i : investigadores) {
                System.out.println(i);
            }
        }
        System.out.println();
    }
}
