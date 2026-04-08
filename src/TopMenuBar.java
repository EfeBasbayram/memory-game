import javax.swing.*;
import javax.swing.event.MenuEvent;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class TopMenuBar extends JMenuBar implements ActionListener
{
    private JMenuItem restart;
    private JMenuItem highScores;
    private JMenuItem aboutTheGame;
    private JMenuItem aboutTheDeveloper;
    private ImageIcon duke;

    TopMenuBar()
    {
        setLayout(new FlowLayout(FlowLayout.CENTER));
        duke = new ImageIcon("Java Project Assets//duke.png");
        // Game Menu Item
        JMenu game = new JMenu("Game");
        restart = new JMenuItem("Restart");
        highScores = new JMenuItem("High Scores");
        game.add(restart);
        game.add(highScores);
        add(game);

        // About Menu Item
        JMenu about = new JMenu("About");
        aboutTheDeveloper = new JMenuItem("About the Developer");
        aboutTheGame = new JMenuItem("About the Game");
        about.add(aboutTheDeveloper);
        about.add(aboutTheGame);
        add(about);

        // Exit Menu Item
        JMenu exit = new JMenu("Exit");
        add(exit);
        ImageIcon exitIcon = new ImageIcon("Java Project Assets//exit.png");
        exit.addMenuListener(new javax.swing.event.MenuListener() {
        @Override
        public void menuSelected(javax.swing.event.MenuEvent e) {
            int reply = JOptionPane.showConfirmDialog(null,
                    "Are you sure you want to exit?",
                    "Exit", JOptionPane.YES_NO_OPTION,
                    0,
                    exitIcon);
            if (reply == JOptionPane.YES_OPTION) System.exit(0);
        }

            @Override
            public void menuDeselected(MenuEvent menuEvent) {

            }

            @Override
            public void menuCanceled(MenuEvent menuEvent) {

            }
        });

        // Add action listeners
        restart.addActionListener(this);
        highScores.addActionListener(this);
        aboutTheGame.addActionListener(this);
        aboutTheDeveloper.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent)
    {
        if (actionEvent.getSource() == restart)
        {
            GameLogic.setPlayerScore(0);
            GameLogic.startGameFromLevel(1);

        }

        else if (actionEvent.getSource() == highScores)
        {
            try {
                Highscores.printHighScores();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        else if (actionEvent.getSource() == aboutTheGame)
        {
            JOptionPane.showMessageDialog(
                    this.getParent(),
                    "Instructions:\nThere are 3 levels in game. It gets gradually harder!\nMatch all pairs of cards to win!",
                    "About the Game",
                    JOptionPane.QUESTION_MESSAGE,
                    duke
            );
        }

        else if (actionEvent.getSource() == aboutTheDeveloper)
        {
            JOptionPane.showMessageDialog(
                    this.getParent(),
                    "Developer: Efe Basbayram\nStudent number: 20210702093",
                    "About the Developer",
                    JOptionPane.QUESTION_MESSAGE,
                    duke
            );
        }
    }
}
