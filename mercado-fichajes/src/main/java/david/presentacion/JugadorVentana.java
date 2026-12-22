package david.presentacion;

import david.dominio.Jugador;
import david.infraestructura.JugadorRepositorio;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class JugadorVentana implements JugadorSalida {
    private final JugadorRepositorio repositorio;

    public JugadorVentana() {
        this(null);
    }

    public JugadorVentana(JugadorRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public void mostrar(List<Jugador> jugadores) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Mercado de Fichajes - David");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(640, 420);
            frame.setLocationRelativeTo(null);

            JTextArea area = new JTextArea();
            area.setEditable(false);
            area.setFont(new Font("Monospaced", Font.PLAIN, 13));
            StringBuilder sb = new StringBuilder();
            sb.append("LISTADO DE JUGADORES EN EL MERCADO\n");
            sb.append("==================================\n");
            for (Jugador j : jugadores) {
                sb.append(j.toString()).append("\n");
            }
            area.setText(sb.toString());

            JPanel panelBotones = new JPanel();
            JButton btnNuevo = new JButton("Registrar Fichaje");
            btnNuevo.addActionListener(e -> {
                if (repositorio != null) {
                    new JugadorFormulario(repositorio, area).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(frame, "Repositorio no disponible en modo solo lectura.");
                }
            });
            panelBotones.add(btnNuevo);

            frame.add(new JScrollPane(area), BorderLayout.CENTER);
            frame.add(panelBotones, BorderLayout.SOUTH);
            frame.setVisible(true);
        });
    }
}
