package david.presentacion;

import david.dominio.Jugador;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class JugadorTabla implements JugadorSalida {
    @Override
    public void mostrar(List<Jugador> jugadores) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Tabla - Mercado de Fichajes");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(680, 400);
            frame.setLocationRelativeTo(null);

            String[] columnas = {"Dorsal", "Nombre", "Posicion", "Club Actual", "Valor (M EUR)"};
            DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
            for (Jugador j : jugadores) {
                modelo.addRow(new Object[]{
                        j.getDorsal(),
                        j.getNombre(),
                        j.getPosicion(),
                        j.getClubActual(),
                        j.getValorMercado()
                });
            }

            JTable tabla = new JTable(modelo);
            frame.add(new JScrollPane(tabla), BorderLayout.CENTER);
            frame.setVisible(true);
        });
    }
}
