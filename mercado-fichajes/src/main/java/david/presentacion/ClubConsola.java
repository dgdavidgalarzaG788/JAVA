package david.presentacion;

import david.dominio.Club;
import java.util.List;

public class ClubConsola {
    public void mostrar(List<Club> clubes) {
        System.out.println("=== MERCADO DE FICHAJES: CLUBES ===");
        if (clubes == null || clubes.isEmpty()) {
            System.out.println("No hay clubes registrados.");
            return;
        }
        for (Club c : clubes) {
            System.out.println(" - " + c);
        }
    }
}
