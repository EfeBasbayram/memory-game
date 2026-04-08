import javax.swing.*; // Checked and Done
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ExitButton extends JButton implements ActionListener
{
    private ImageIcon exitIcon;

    ExitButton()
    {
        super("Exit");
        setBounds(300, 300, 125, 30);
        setFocusable(false);
        addActionListener(this);
        exitIcon = new ImageIcon("Java Project Assets//exit.png");
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent)
    {
        int reply = JOptionPane.showConfirmDialog(this.getParent() ,
                "Are you sure you want to exit?",
                "Exit", JOptionPane.YES_NO_OPTION,
                0,
                exitIcon);
        if (reply == JOptionPane.YES_OPTION) System.exit(0);
    }
}
