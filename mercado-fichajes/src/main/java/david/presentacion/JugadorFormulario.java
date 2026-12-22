package david.presentacion;

import david.dominio.Jugador;
import david.infraestructura.JugadorRepositorio;
import javax.swing.*;
import java.awt.*;

public class JugadorFormulario extends JFrame {
    private final JTextField txtDorsal = new JTextField();
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtPosicion = new JTextField();
    private final JTextField txtClub = new JTextField();
    private final JTextField txtValor = new JTextField();

    public JugadorFormulario(JugadorRepositorio repositorio, JTextArea areaSalida) {
        setTitle("Registrar Nuevo Jugador");
        setSize(400, 280);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 2, 8, 8));

        add(new JLabel("Dorsal:"));
        add(txtDorsal);
        add(new JLabel("Nombre:"));
        add(txtNombre);
        add(new JLabel("Posicion:"));
        add(txtPosicion);
        add(new JLabel("Club Actual:"));
        add(txtClub);
        add(new JLabel("Valor Mercado (M EUR):"));
        add(txtValor);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> {
            try {
                Jugador j = new Jugador(
                        Integer.parseInt(txtDorsal.getText().trim()),
                        txtNombre.getText().trim(),
                        txtPosicion.getText().trim(),
                        txtClub.getText().trim(),
                        Double.parseDouble(txtValor.getText().trim())
                );
                repositorio.guardar(j);
                if (areaSalida != null) {
                    areaSalida.append(j.toString() + "\n");
                }
                JOptionPane.showMessageDialog(this, "Jugador registrado con exito.");
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Verifica que dorsal y valor sean numericos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dispose());

        add(btnGuardar);
        add(btnCancelar);
    }
}
