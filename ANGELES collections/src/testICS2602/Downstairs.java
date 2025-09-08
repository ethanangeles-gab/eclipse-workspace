package testICS2602;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.Rectangle2D;

public class Downstairs extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Create a Graphics2D object
        Graphics2D g2d = (Graphics2D) g;

        // Define the gradient colors
        Color color1 = Color.MAGENTA;
        Color color2 = Color.BLUE;

        // Create a gradient paint object for a vertical gradient from top to bottom
        GradientPaint gradient = new GradientPaint(0, 0, color1, 0, getHeight(), color2);

        // Set the gradient as the background paint
        g2d.setPaint(gradient);

        // Fill the entire panel with the gradient
        g2d.fillRect(0, 0, getWidth(), getHeight());

        // Draw some text on top of the gradient
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        String text = "don't fall for me either.";
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(text);
        int x = (getWidth() - textWidth) / 2;
        int y = getHeight() / 2;
        g2d.drawString(text, x, y);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                JFrame frame = new JFrame("el dungaw once said...");
                Downstairs panel = new Downstairs();
                frame.add(panel);
                frame.setSize(400, 300);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setVisible(true);
            }
        });
    }
}