
import javax.swing.*;
import java.awt.*;
public class Border {
    public static void main(String[] args){
        JFrame frame = new JFrame("Ejemplo BorderLayout");
        frame.setLayout(new BorderLayout());

// Arriba (NORTH)
        JLabel titulo = new JLabel("Contenido Principal", SwingConstants.CENTER);
        frame.add(titulo, BorderLayout.NORTH);

// Centro (CENTER) → usamos un panel con GridLayout para el formulario
        JPanel centro = new JPanel(new GridLayout(3, 2, 5, 5));
        centro.add(new JLabel("Nombre:"));
        centro.add(new JTextField(15));
        centro.add(new JLabel("Primer Apellido:"));
        centro.add(new JTextField(15));
        centro.add(new JLabel("Segundo Apellido:"));
        centro.add(new JTextField(15));
        frame.add(centro, BorderLayout.CENTER);

// Abajo (SOUTH) → botones
        JPanel abajo = new JPanel(new BorderLayout());
        abajo.add(new JButton("Cancelar"), BorderLayout.WEST);
        abajo.add(new JButton("Guardar"), BorderLayout.EAST);
        frame.add(abajo, BorderLayout.SOUTH);

        frame.pack();
        frame.setVisible(true);
    }
}
