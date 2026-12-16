import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Simple Task Manager");

            frame.setSize(600, 400);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            JLabel title = new JLabel("My Daily Tasks");
            title.setFont(new Font("Arial", Font.BOLD, 24));

            JButton addButton = new JButton("Add Task");

            JPanel panel = new JPanel();
            panel.add(title);
            panel.add(addButton);

            frame.add(panel);

            frame.setVisible(true);
        });
    }
}