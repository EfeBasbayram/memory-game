import javax.swing.*; // Checked and Done

public class CyberSecurityAssets extends Assets
{
    public CyberSecurityAssets()
    {
        super();
    }

    @Override
    public void initializeCards()
    {
        cards.add(new trojan());
        cards.add(new hacker());
        cards.add(new security());
        cards.add(new website());
        cards.add(new ads());
        cards.add(new virus());
        cards.add(new bug());
        cards.add(new hook());
        cards.add(new firewall());

    }
}

// Implementation of the images and game cards.
class trojan extends Card
{
    trojan()
    {
        super("trojan", new ImageIcon("Java Project Assets//Level2-CyberSecurityAssets//0.png"));
    }
}

class hacker extends Card
{
    hacker()
    {
        super("hacker", new ImageIcon("Java Project Assets//Level2-CyberSecurityAssets//1.png"));
    }
}

class security extends Card
{
    security()
    {
        super("security", new ImageIcon("Java Project Assets//Level2-CyberSecurityAssets//2.png"));
    }
}

class website extends Card
{
    website()
    {
        super("website", new ImageIcon("Java Project Assets//Level2-CyberSecurityAssets//3.png"));
    }
}

class ads extends Card
{
    ads()
    {
        super("ads", new ImageIcon("Java Project Assets//Level2-CyberSecurityAssets//4.png"));
    }
}

class virus extends Card
{
    virus()
    {
        super("virus", new ImageIcon("Java Project Assets//Level2-CyberSecurityAssets//5.png"));
    }
}

class bug extends Card
{
    bug()
    {
        super("bug", new ImageIcon("Java Project Assets//Level2-CyberSecurityAssets//6.png"));
    }
}

class hook extends Card
{
    hook()
    {
        super("hook", new ImageIcon("Java Project Assets//Level2-CyberSecurityAssets//7.png"));
    }
}

class firewall extends Card
{
    firewall()
    {
        super("firewall", new ImageIcon("Java Project Assets//Level2-CyberSecurityAssets//8.png"));
    }
}


