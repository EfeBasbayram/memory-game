import javax.swing.*; // Checked and Done

public class MainFrame extends JFrame
{
    MainFrame()
    {
        //Main Frame
        super("Memory card game");
        add(new MainScreen());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

}
