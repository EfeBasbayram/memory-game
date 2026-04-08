import javax.swing.*;

public class GamingComputerAssets extends Assets
{
    public GamingComputerAssets()
    {
        super();
    }

    @Override
    public void initializeCards()
    {
        cards.add(new button());
        cards.add(new fan());
        cards.add(new graphicCard());
        cards.add(new motherBoard());
        cards.add(new mouse());
        cards.add(new performance());
        cards.add(new processor());
        cards.add(new ram());
        cards.add(new screen());
    }
}

// Implementation of the images and game cards.

class button extends Card
{
    button()
    {
        super("button", new ImageIcon("Java Project Assets//Level3-GamingComputerAssets//button.png"));
    }
}

class fan extends Card
{
    fan()
    {
        super("fan", new ImageIcon("Java Project Assets//Level3-GamingComputerAssets//fan.png"));
    }
}

class graphicCard extends Card
{
    graphicCard()
    {
        super("graphicCard", new ImageIcon("Java Project Assets//Level3-GamingComputerAssets//graphicCard.png"));
    }
}

class motherBoard extends Card
{
    motherBoard()
    {
        super("motherBoard", new ImageIcon("Java Project Assets//Level3-GamingComputerAssets//motherBoard.png"));
    }
}

class mouse extends Card
{
    mouse()
    {
        super("mouse", new ImageIcon("Java Project Assets//Level3-GamingComputerAssets//mouse.png"));
    }
}

class performance extends Card
{
    performance()
    {
        super("performance", new ImageIcon("Java Project Assets//Level3-GamingComputerAssets//performance.png"));
    }
}

class processor extends Card
{
    processor()
    {
        super("processor", new ImageIcon("Java Project Assets//Level3-GamingComputerAssets//processor.png"));
    }
}

class ram extends Card
{
    ram()
    {
        super("ram", new ImageIcon("Java Project Assets//Level3-GamingComputerAssets//ram.png"));
    }
}

class screen extends Card
{
    screen()
    {
        super("screen", new ImageIcon("Java Project Assets//Level3-GamingComputerAssets//screen.png"));
    }
}









