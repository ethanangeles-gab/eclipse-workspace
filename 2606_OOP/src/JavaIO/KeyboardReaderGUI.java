package JavaIO;
import javax.swing.JOptionPane;
public class KeyboardReaderGUI{
    public static void main(String [] args){
        String name = JOptionPane.showInputDialog("What is your name?");

        String msg = "Hello " + name + "!";

        JOptionPane.showMessageDialog(null, msg, "Greetings", JOptionPane.ERROR_MESSAGE);
    }

}