import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Card {
    public static void main(String args[])
    {

        // Ventana principal
        JFrame frame = new JFrame("Formulario con CardLayout");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel principal con CardLayout
        JPanel cards = new JPanel(new CardLayout());

        // ------------------ FORMULARIO ------------------
        JPanel formPanel = new JPanel(new BorderLayout(10, 10));

        // Título
        JLabel titulo = new JLabel("Contenido Principal", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        formPanel.add(titulo, BorderLayout.NORTH);

        // Formulario en el centro
        JPanel centro = new JPanel(new GridLayout(3, 2, 10, 10));
        centro.add(new JLabel("Nombre:"));
        centro.add(new JTextField(15));
        centro.add(new JLabel("Primer Apellido:"));
        centro.add(new JTextField(15));
        centro.add(new JLabel("Segundo Apellido:"));
        centro.add(new JTextField(15));
        formPanel.add(centro, BorderLayout.CENTER);

        // Botones abajo
        JPanel abajo = new JPanel(new BorderLayout());
        JButton btnCancelar = new JButton("Cancelar");
        JButton btnGuardar = new JButton("Guardar");
        abajo.add(btnCancelar, BorderLayout.WEST);
        abajo.add(btnGuardar, BorderLayout.EAST);

        formPanel.add(abajo, BorderLayout.SOUTH);

        // ------------------ AGREGAR LA "CARTA" ------------------
        cards.add(formPanel, "Formulario");

        // ------------------ CONFIGURAR FRAME ------------------
        frame.add(cards);
        frame.setSize(400, 250);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }
}
