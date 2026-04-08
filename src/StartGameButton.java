import javax.swing.*;
import java.awt.event.*;

public class StartGameButton extends JButton implements ActionListener
{
    StartGameButton()
    {
        super("Start Game");
        setBounds(300, 150, 125, 30);
        setFocusable(false);
        addActionListener(this);
    }

        @Override
        public void actionPerformed(ActionEvent actionEvent)
        {
            JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
            currentFrame.dispose();
            GameLogic.initializeDeck();
            GameFrame.setCurrentGameFrame(new GameFrame());
            GameFrame.getCurrentGameFrame().addButtons();
        }
}

