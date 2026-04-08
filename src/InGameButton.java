import javax.swing.*; // Improvements and readability
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InGameButton extends JButton implements ActionListener ,Runnable {
    private ImageIcon frontSide;
    private Card backSide;
    private static int timesClicked = 0;
    private static Card firstClickedCard;
    private static Card secondClickedCard;
    private static List<InGameButton> clickedButtons = new ArrayList<>();
    private ImageIcon duke = new ImageIcon("Java Project Assets//duke.png");

    InGameButton() {
        ImageIcon defaultLevel1 = new ImageIcon("Java Project Assets//Level1-InternetAssets//no_image.png");
        ImageIcon defaultLevel2 = new ImageIcon("Java Project Assets//Level2-CyberSecurityAssets//no_image.png");
        ImageIcon defaultLevel3 = new ImageIcon("Java Project Assets//Level3-GamingComputerAssets//no_image.png");

        if (GameLogic.getCurrentLevel() == 1) setFrontSide(defaultLevel1);
        else if (GameLogic.getCurrentLevel() == 2) setFrontSide(defaultLevel2);
        else if (GameLogic.getCurrentLevel() == 3) setFrontSide(defaultLevel3);

        setIcon(getFrontSide());
        setOpaque(true);
        setFocusable(false);
        setPreferredSize(new Dimension(130, 130));
        setBackground(Color.WHITE);
        addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        boolean isGameLost = false;
        this.setIcon(getBackSide().getIcon());
        this.setDisabledIcon(backSide.getIcon());
        if (getTimesClicked() == 0) // If first button clicked
        {
            timesClicked++;
            setFirstClickedCard(this.backSide);
            this.setEnabled(false);
            clickedButtons.add(this);
        }
        else if (timesClicked == 1)  // If second button clicked
        {
            timesClicked++;
            setSecondClickedCard(this.backSide);
            this.setEnabled(false);
            clickedButtons.add(this);
            boolean result = Card.compareCards(firstClickedCard, secondClickedCard); // Check if the match is correct
            if (result) // If correct
            {
                if (GameLogic.getCurrentLevel() == 1 )
                    GameLogic.setPlayerScore(GameLogic.getPlayerScore() + 5);

                else if (GameLogic.getCurrentLevel() == 2 )
                    GameLogic.setPlayerScore(GameLogic.getPlayerScore() + 4);

                else if (GameLogic.getCurrentLevel() == 3 )
                    GameLogic.setPlayerScore(GameLogic.getPlayerScore() + 3);

                for (InGameButton button : clickedButtons)
                    GameLogic.getCurrentDeck().remove(button);
                clickedButtons.clear();
            }
            else // If not correct
            {
                if (GameLogic.getCurrentLevel() == 1 ) GameLogic.setPlayerScore(GameLogic.getPlayerScore() - 1);
                else if (GameLogic.getCurrentLevel() == 2 ) GameLogic.setPlayerScore(GameLogic.getPlayerScore() - 2);
                else if (GameLogic.getCurrentLevel() == 3 ) GameLogic.setPlayerScore(GameLogic.getPlayerScore() - 3);
                GameLogic.setTriesLeft(GameLogic.getTriesLeft() - 1);
                InformationBar.updateInformationLabel(GameFrame.getInformationBar());

                if (GameLogic.getCurrentLevel() == 3) // shuffle cards if its level 3
                {
                    new Thread(this).start();
                }
                if (GameLogic.getTriesLeft() == 0) // check if user out of tries
                    isGameLost = true;

                Timer timer = new Timer(500, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        for (InGameButton button : clickedButtons) {
                            button.setIcon(button.getFrontSide());
                            button.setEnabled(true);
                        }
                        clickedButtons.clear();
                    }
                });
                timer.setRepeats(false);
                timer.start();
            }
            timesClicked = 0;
        }

        if (GameLogic.getCurrentDeck().isEmpty() && !isGameLost)  // Check if they won the game
        {
            JOptionPane.showMessageDialog(this.getParent(), "Congrats you won!!", null, JOptionPane.INFORMATION_MESSAGE, duke);

            if (GameLogic.getCurrentLevel() == 3) {
                JOptionPane.showMessageDialog(this.getParent(), GameLogic.getPlayerScore(), null, JOptionPane.INFORMATION_MESSAGE, duke);
                String username = JOptionPane.showInputDialog("Enter your username for high scores");
                try {
                    Highscores.addToHighScores(new User(username,GameLogic.getPlayerScore()));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            else
                GameLogic.startGameFromLevel(GameLogic.getCurrentLevel() + 1);
        }
        else if (isGameLost)  // Check if they lost the game
        {
            String username = JOptionPane.showInputDialog("Enter your username for high scores");
            try {
                Highscores.addToHighScores(new User(username,GameLogic.getPlayerScore()));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            JOptionPane.showMessageDialog(this.getParent(), "You lost,try again !", "You Lost!", JOptionPane.ERROR_MESSAGE, duke);
            GameLogic.setPlayerScore(0);
            GameLogic.startGameFromLevel(1);
        }
    }

    // Getters and Setters
    public ImageIcon getFrontSide() {
        return frontSide;
    }

    public void setFrontSide(ImageIcon frontSide) {
        this.frontSide = frontSide;
    }

    public Card getBackSide() {
        return backSide;
    }

    public void setBackSide(Card backSide) {
        this.backSide = backSide;
    }

    public int getTimesClicked() {
        return timesClicked;
    }

    public void setTimesClicked(int timesClicked) {
        InGameButton.timesClicked = timesClicked;
    }

    public Card getFirstClickedCard() {
        return firstClickedCard;
    }

    public void setFirstClickedCard(Card firstClickedCard) {
        InGameButton.firstClickedCard = firstClickedCard;
    }

    public Card getSecondClickedCard() {
        return secondClickedCard;
    }

    public void setSecondClickedCard(Card secondClickedCard) {
        InGameButton.secondClickedCard = secondClickedCard;
    }

    @Override
    public void run()
    {
        List<Card> temp = new ArrayList<>();
        for (InGameButton button : GameLogic.getCurrentDeck())
        {
            temp.add(button.getBackSide());
        }
        Collections.shuffle(temp);
        for (int i = 0; i < temp.size(); i++) GameLogic.getCurrentDeck().get(i).setBackSide(temp.get(i));

    }
}
