import javax.swing.*;

import java.awt.*;

public class Ejercicio2 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Ejemplo BorderLayout");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 250);

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        // Parte superior (NORTH)
        JPanel panelNorte = new JPanel(new FlowLayout());
        panelNorte.add(new JLabel("Nombre:"));
        panelNorte.add(new JTextField(10));
        panel.add(panelNorte, BorderLayout.NORTH);

        // Centro (CENTER)
        JPanel panelCentro = new JPanel(new GridLayout(2, 2, 5, 5));
        panelCentro.add(new JLabel("Primer Apellido:"));
        panelCentro.add(new JTextField(10));
        panelCentro.add(new JLabel("Segundo Apellido:"));
        panelCentro.add(new JTextField(10));
        panel.add(panelCentro, BorderLayout.CENTER);

        // Parte inferior (SOUTH)
        JPanel panelSur = new JPanel(new FlowLayout());
        panelSur.add(new JButton("Guardar"));
        panelSur.add(new JButton("Cancelar"));
        panel.add(panelSur, BorderLayout.SOUTH);

        frame.add(panel);
        frame.setVisible(true);
    }
}