package david.infraestructura;

import david.dominio.Jugador;
import java.util.List;

public interface JugadorRepositorio {
    List<Jugador> obtenerTodos();
    void guardar(Jugador jugador);
}
