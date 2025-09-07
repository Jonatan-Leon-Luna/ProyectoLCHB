import javax.swing.*;
import java.awt.*;
public class Flow {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Ejemplo FlowLayout");
        frame.setLayout(new BorderLayout());

// Título arriba
        frame.add(new JLabel("Contenido Principal", SwingConstants.CENTER), BorderLayout.NORTH);

        // Centro → formulario con FlowLayout
        JPanel centro = new JPanel(new FlowLayout(FlowLayout.LEFT));
        centro.add(new JLabel("Nombre:"));
        centro.add(new JTextField(10));
        centro.add(new JLabel("Primer Apellido:"));
        centro.add(new JTextField(10));
        centro.add(new JLabel("Segundo Apellido:"));
        centro.add(new JTextField(10));
        frame.add(centro, BorderLayout.CENTER);

        // Abajo → botones
        JPanel abajo = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        abajo.add(new JButton("Cancelar"));
        abajo.add(new JButton("Guardar"));
        frame.add(abajo, BorderLayout.SOUTH);

        frame.pack();
        frame.setVisible(true);
    }
}
