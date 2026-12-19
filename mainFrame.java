import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class mainFrame extends JPanel implements ActionListener{
    JButton button = new JButton();

    public mainFrame()
    {
        button.addActionListener(this);
        add(button);
    }
    public static void main(String[]args)
    {
        JFrame frame = new JFrame("Hello");
        JPanel panel = new JPanel();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 250);
        frame.setLocationRelativeTo(null);
       
       

        frame.add(panel);
        
        frame.setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == button)
        {
            System.out.println("Clicked");
        }
            
    }
}
