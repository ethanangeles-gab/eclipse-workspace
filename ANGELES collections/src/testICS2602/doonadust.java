//SURVEY 1
package testICS2602;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class doonadust {
    private JFrame frame;
    private JPanel panel;
    private JLabel questionLabel;
    private ButtonGroup buttonGroup;
    private JRadioButton option1;
    private JRadioButton option2;
    private JButton nextButton;

    private int currentQuestion = 0;
    private String[] questions = {
            "1. Did you eat your breakfast?",
            "2. Let's be friends?",
            "3. Are you sure about that?"
    };

    private doonadust() {
        frame = new JFrame("Survey App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLayout(new BorderLayout());

        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        questionLabel = new JLabel(questions[currentQuestion]);
        panel.add(questionLabel);

        buttonGroup = new ButtonGroup();
        option1 = new JRadioButton("Yes");
        option2 = new JRadioButton("No");
        buttonGroup.add(option1);
        buttonGroup.add(option2);
        panel.add(option1);
        panel.add(option2);

        nextButton = new JButton("Next");
        nextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (currentQuestion < questions.length - 1) {
                    currentQuestion++;
                    questionLabel.setText(questions[currentQuestion]);
                    buttonGroup.clearSelection();
                } else {
                    // Survey completed
                    JOptionPane.showMessageDialog(frame, "Let's go!");
                    frame.dispose();
                }
            }
        });

        panel.add(nextButton);

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new doonadust();
            }
        });
    }
}
