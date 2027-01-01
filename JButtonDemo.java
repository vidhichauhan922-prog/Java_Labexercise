

package swing;
import javax.swing.*;

public class JButtonDemo
{
    public static void main(String[] args)
    {
        // create frame
        JFrame f = new JFrame("JButton Example");

        // create panel
        JPanel panel = new JPanel();

        // create button
        JButton btn = new JButton("Click Me");

        // add button to panel
        panel.add(btn);

        // add panel to frame
        f.add(panel);

        // frame settings
        f.setSize(300,150);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
