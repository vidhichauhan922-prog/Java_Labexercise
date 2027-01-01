
import javax.swing.*;

public class JlabelDemo
{
    public static void main(String[] args)
    {
        // Create Frame
        JFrame f = new JFrame("JLabel Example");

        // Create Label
        JLabel lbl = new JLabel("Java swing label demo", JLabel.CENTER);

        // Add Label to Frame
        f.add(lbl);

        // Frame Settings
        f.setSize(300, 150);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}