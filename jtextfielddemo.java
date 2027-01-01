
package swing;
import javax.swing.*;

public class jtextfielddemo
{
    public static void main(String[] args)
    {
        JFrame f = new JFrame("JtextField example");

        JPanel panel = new JPanel();

        JTextField jtf = new JTextField(20);

        panel.add(jtf);

        // Directly add PasswordField without variable
        panel.add(new JPasswordField(20));

        f.add(panel);

        // Frame settings
        f.setSize(300, 150);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}