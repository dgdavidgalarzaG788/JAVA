package david;

import david.dominio.Jugador;
import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {
    @Test
    public void testCrearJugador() {
        Jugador j = new Jugador(10, "Kylian Mbappe", "Delantero", "Real Madrid", 180.0);
        assertEquals(10, j.getDorsal());
        assertEquals("Kylian Mbappe", j.getNombre());
        assertEquals(180.0, j.getValorMercado(), 0.01);
    }
}
