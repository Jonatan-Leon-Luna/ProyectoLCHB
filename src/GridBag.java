import javax.swing.*;
import java.awt.*;
public class GridBag {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Ejemplo GridBagLayout");
        frame.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5,5,5,5);

// Título (ocupa 2 columnas)
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        frame.add(new JLabel("Contenido Principal", SwingConstants.CENTER), c);

// Nombre
        c.gridwidth = 1; c.gridy = 1;
        frame.add(new JLabel("Nombre:"), c);
        c.gridx = 1;
        frame.add(new JTextField(15), c);

// Primer apellido
        c.gridx = 0; c.gridy = 2;
        frame.add(new JLabel("Primer Apellido:"), c);
        c.gridx = 1;
        frame.add(new JTextField(15), c);

// Segundo apellido
        c.gridx = 0; c.gridy = 3;
        frame.add(new JLabel("Segundo Apellido:"), c);
        c.gridx = 1;
        frame.add(new JTextField(15), c);

// Botones
        c.gridy = 4; c.gridx = 0;
        frame.add(new JButton("Cancelar"), c);
        c.gridx = 1;
        frame.add(new JButton("Guardar"), c);

        frame.pack();
        frame.setVisible(true);
    }
}
