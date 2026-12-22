package david.presentacion;

import david.dominio.Jugador;
import java.util.List;

public class JugadorConsola implements JugadorSalida {
    @Override
    public void mostrar(List<Jugador> jugadores) {
        System.out.println("=== MERCADO DE FICHAJES: JUGADORES ===");
        if (jugadores == null || jugadores.isEmpty()) {
            System.out.println("No hay jugadores registrados en el mercado.");
            return;
        }
        for (Jugador j : jugadores) {
            System.out.println(" - " + j);
        }
        System.out.println("Total jugadores: " + jugadores.size());
    }
}
