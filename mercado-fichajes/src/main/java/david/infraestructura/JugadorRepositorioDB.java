package david.infraestructura;

import david.dominio.Jugador;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JugadorRepositorioDB implements JugadorRepositorio {
    private final String url;
    private final String usuario;
    private final String clave;

    public JugadorRepositorioDB(String url, String usuario, String clave) {
        this.url = url;
        this.usuario = usuario;
        this.clave = clave;
        inicializarTabla();
    }

    private void inicializarTabla() {
        String sql = "CREATE TABLE IF NOT EXISTS jugadores ("
                + "id INT AUTO_INCREMENT PRIMARY KEY,"
                + "dorsal INT NOT NULL,"
                + "nombre VARCHAR(100) NOT NULL,"
                + "posicion VARCHAR(50) NOT NULL,"
                + "club_actual VARCHAR(100) NOT NULL,"
                + "valor_mercado DOUBLE NOT NULL"
                + ")";
        try (Connection conn = DriverManager.getConnection(url, usuario, clave);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.err.println("Error inicializando BD de jugadores: " + e.getMessage());
        }
    }

    @Override
    public List<Jugador> obtenerTodos() {
        List<Jugador> jugadores = new ArrayList<>();
        String sql = "SELECT dorsal, nombre, posicion, club_actual, valor_mercado FROM jugadores";
        try (Connection conn = DriverManager.getConnection(url, usuario, clave);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                jugadores.add(new Jugador(
                        rs.getInt("dorsal"),
                        rs.getString("nombre"),
                        rs.getString("posicion"),
                        rs.getString("club_actual"),
                        rs.getDouble("valor_mercado")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error consultando BD de jugadores: " + e.getMessage());
        }
        return jugadores;
    }

    @Override
    public void guardar(Jugador jugador) {
        String sql = "INSERT INTO jugadores (dorsal, nombre, posicion, club_actual, valor_mercado) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(url, usuario, clave);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, jugador.getDorsal());
            ps.setString(2, jugador.getNombre());
            ps.setString(3, jugador.getPosicion());
            ps.setString(4, jugador.getClubActual());
            ps.setDouble(5, jugador.getValorMercado());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error insertando jugador en BD: " + e.getMessage());
        }
    }
}
