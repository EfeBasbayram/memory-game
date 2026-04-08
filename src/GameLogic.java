import java.util.*; // Might require improvement

public class GameLogic
{
    private static int currentLevel = 1;
    private static int triesLeft = 18;
    private static int playerScore = 0;
    private static List<InGameButton> currentDeck = new ArrayList<>();

    static void initializeDeck() // method to initialize the buttons
    {
        Assets currentAssets;
        if ( getCurrentLevel() == 1 )
        {
            currentAssets = new InternetAssets();
            setTriesLeft(18);
        }
        else if ( getCurrentLevel() == 2)
        {
            currentAssets = new CyberSecurityAssets();
            setTriesLeft(15);
        }
        else if ( getCurrentLevel() == 3)
        {
            currentAssets = new GamingComputerAssets();
            setTriesLeft(12);
        }
        else currentAssets = new InternetAssets();

        for ( int i = 0; i < 8; i++ ) // Loop that attaches Assets to Buttons
        {
            InGameButton buttonOne = new InGameButton();
            InGameButton buttonTwo = new InGameButton();
            buttonOne.setBackSide(currentAssets.getCards().getFirst());
            buttonTwo.setBackSide(currentAssets.getCards().getFirst());
            currentDeck.add(buttonOne);
            currentDeck.add(buttonTwo);
            currentAssets.getCards().removeFirst();
        }
        Collections.shuffle(currentDeck);
    }

    public static void startGameFromLevel ( int level )
    {
        GameLogic.setCurrentLevel(level);
        GameLogic.getCurrentDeck().clear();
        GameFrame.getCurrentGameFrame().clearButtons();
        GameLogic.initializeDeck();
        GameFrame.getCurrentGameFrame().addButtons();
        InformationBar.updateInformationLabel(GameFrame.getInformationBar());
    }

    // Getters And Setters
    public static int getCurrentLevel() {
        return currentLevel;
    }

    public static void setCurrentLevel(int currentLevel) {
        GameLogic.currentLevel = currentLevel;
    }

    public static int getTriesLeft() {
        return triesLeft;
    }

    public static void setTriesLeft(int triesLeft) {
        GameLogic.triesLeft = triesLeft;
    }

    public static int getPlayerScore() {
        return playerScore;
    }

    public static void setPlayerScore(int playerScore) {
        GameLogic.playerScore = playerScore;
    }

    public static List<InGameButton> getCurrentDeck() {
        return currentDeck;
    }

    public static void setCurrentDeck(List<InGameButton> currentDeck) {
        GameLogic.currentDeck = currentDeck;
    }

}
