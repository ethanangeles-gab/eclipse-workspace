package testICS2602;
import javax.swing.*;
import java.awt.*;

public class Doonasoft extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Set background color
        setBackground(Color.BLACK);

        // Define four colors
        Color color1 = Color.YELLOW;
        Color color2 = Color.GREEN;
        Color color3 = Color.GREEN;
        Color color4 = Color.GREEN;

        // Set the drawing color and draw rectangles with different colors
        g.setColor(color1);
        g.fillRect(50, 50, 100, 100);

        g.setColor(color2);
        g.fillRect(200, 50, 100, 100);

        g.setColor(color3);
        g.fillRect(50, 200, 100, 100);

        g.setColor(color4);
        g.fillRect(200, 200, 100, 100);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                JFrame frame = new JFrame("Doonasoft");
                Doonasoft panel = new Doonasoft();
                frame.add(panel);
                frame.setSize(400, 400);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setVisible(true);
            }
        });
    }
}
