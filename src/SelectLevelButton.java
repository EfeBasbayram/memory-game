import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SelectLevelButton extends JButton implements ActionListener {

    Object[] options = {1, 2, 3};

    private ImageIcon duke;

    SelectLevelButton() {
        super("Select Level");
        setBounds(300, 200, 125, 30);
        setFocusable(false);
        addActionListener(this);
        duke = new ImageIcon("Java Project Assets//duke.png");
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {

        int level = JOptionPane.showOptionDialog(
                this.getParent(),
                "What level would you like to play",
                "Select Level",
                JOptionPane.YES_NO_CANCEL_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                duke,
                options,
                options[0]
        );
        if (level != JOptionPane.CLOSED_OPTION)
        {
            GameLogic.setCurrentLevel((int)options[level]);
        }
        JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
        currentFrame.dispose();
        GameLogic.initializeDeck();
        GameFrame.setCurrentGameFrame(new GameFrame());
    }
}
