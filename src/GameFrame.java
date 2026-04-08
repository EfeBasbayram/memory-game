import javax.swing.*; // Checked and Done
import java.awt.*;

public class GameFrame extends JFrame
{
    private TopMenuBar topMenuBar = new TopMenuBar();
    private static InformationBar informationBar = new InformationBar();
    private static GameFrame currentGameFrame;
    private JPanel panelForButtons;
    GameFrame()
    {
        // Game Frame
        super("Flash Cards Game");
        setSize(570, 660);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        // Menu Bar
        setJMenuBar(topMenuBar);

        // Information Bar;
        add(informationBar, BorderLayout.NORTH);

        // Adding buttons
        panelForButtons = new JPanel();
        panelForButtons.setLayout(new FlowLayout());
        this.addButtons();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void addButtons()
    {
        for (InGameButton button : GameLogic.getCurrentDeck())
            panelForButtons.add(button);

        this.add(panelForButtons);
    }

    public void clearButtons()
    {
        panelForButtons.removeAll();
        panelForButtons.revalidate();
        panelForButtons.repaint();
    }


    // Getters and Setters


    public TopMenuBar getTopMenuBar() {
        return topMenuBar;
    }

    public void setTopMenuBar(TopMenuBar topMenuBar) {
        this.topMenuBar = topMenuBar;
    }

    public static GameFrame getCurrentGameFrame() {
        return currentGameFrame;
    }

    public static void setCurrentGameFrame(GameFrame currentGameFrame) {
        GameFrame.currentGameFrame = currentGameFrame;
    }

    public static InformationBar getInformationBar() {
        return informationBar;
    }

    public static void setInformationBar(InformationBar informationBar) {
        GameFrame.informationBar = informationBar;
    }
}
