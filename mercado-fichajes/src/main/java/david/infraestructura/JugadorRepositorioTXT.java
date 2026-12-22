package david.infraestructura;

import david.dominio.Jugador;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class JugadorRepositorioTXT implements JugadorRepositorio {
    private final String rutaArchivo;

    public JugadorRepositorioTXT(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public List<Jugador> obtenerTodos() {
        List<Jugador> jugadores = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] partes = linea.split(";");
                if (partes.length == 5) {
                    int dorsal = Integer.parseInt(partes[0].trim());
                    String nombre = partes[1].trim();
                    String posicion = partes[2].trim();
                    String club = partes[3].trim();
                    double valor = Double.parseDouble(partes[4].trim());
                    jugadores.add(new Jugador(dorsal, nombre, posicion, club, valor));
                }
            }
        } catch (IOException e) {
            System.err.println("Error leyendo TXT de jugadores: " + e.getMessage());
        }
        return jugadores;
    }

    @Override
    public void guardar(Jugador jugador) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo, true))) {
            bw.write(String.format("%d;%s;%s;%s;%.1f",
                    jugador.getDorsal(),
                    jugador.getNombre(),
                    jugador.getPosicion(),
                    jugador.getClubActual(),
                    jugador.getValorMercado()));
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Error guardando TXT de jugadores: " + e.getMessage());
        }
    }
}
