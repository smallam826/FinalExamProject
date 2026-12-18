import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
public class mainFrame extends JPanel implements ActionListener
    public static void main(String[]args)
    {
        JFrame frame = new JFrame("Hello");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 250);
        frame.setLocationRelativeTo(null);
        JLabel label = new JLabel("Hello, Swing", JLabel.CENTER);
        frame.add(label);

        frame.setVisible(true);
    }
}
