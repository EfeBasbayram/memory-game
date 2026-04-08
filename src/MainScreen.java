import javax.swing.*;
import java.awt.*;

public class MainScreen extends JLabel
{
    MainScreen()
    {
        // Main Screen
        super("Memory card game");
        ImageIcon background = new ImageIcon("Java Project Assets//background.jpg");
        setIcon(background);
        setHorizontalTextPosition(JLabel.CENTER);
        setVerticalTextPosition(JLabel.TOP);
        setForeground(new Color(119, 177, 218));
        setFont(new Font("Arial Hebrew", Font.ITALIC | Font.BOLD, 30));
        setIconTextGap(-100);
        setVerticalAlignment(JLabel.CENTER);
        setHorizontalAlignment(JLabel.CENTER);
        setBounds(0, 0, background.getIconWidth(), background.getIconHeight());

        // Adding Buttons
        add(new StartGameButton());
        add(new SelectLevelButton());
        add(new InstructionsButton());
        add(new ExitButton());
    }
}
