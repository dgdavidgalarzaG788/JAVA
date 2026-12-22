package david;

import david.aplicacion.JugadorRepositorioFactory;
import david.aplicacion.JugadorSalidaFactory;
import david.dominio.Configuracion;
import david.dominio.Jugador;
import david.infraestructura.ClubRepositorioJSON;
import david.infraestructura.JugadorRepositorio;
import david.presentacion.ClubConsola;
import david.presentacion.JugadorSalida;
import java.util.List;

public class App {
    public static void main(String[] args) {
        Configuracion config = Configuracion.cargar("config.json");

        JugadorRepositorio jugadorRepo = JugadorRepositorioFactory.crear(config);
        List<Jugador> jugadores = jugadorRepo.obtenerTodos();

        JugadorSalida salida = JugadorSalidaFactory.crear(config.getSalida(), jugadorRepo);
        salida.mostrar(jugadores);

        // Tambien muestra los clubes registrados en consola
        ClubRepositorioJSON clubRepo = new ClubRepositorioJSON(config.getRutaClubesJson());
        new ClubConsola().mostrar(clubRepo.obtenerTodos());
    }
}
