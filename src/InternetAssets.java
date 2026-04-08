import javax.swing.*; // Checked and Done

public class InternetAssets extends Assets{
    public InternetAssets()
    {
        super();
    }

    @Override
    public void initializeCards()
    {
        cards.add(new chatgpt());
        cards.add(new discord());
        cards.add(new github());
        cards.add(new google());
        cards.add(new linux());
        cards.add(new mozilla());
        cards.add(new reddit());
        cards.add(new safari());
        cards.add(new spotify());
    }
}


// Implementation of the images and game cards.

class chatgpt extends Card
{
    chatgpt()
    {
        super("chatgpt", new ImageIcon("Java Project Assets//Level1-InternetAssets//chatgpt.png"));
    }
}

class discord extends Card {
    discord()
    {
        super("discord", new ImageIcon("Java Project Assets//Level1-InternetAssets//discord.png"));
    }
}

class github extends Card {
    github()
    {
        super("github", new ImageIcon("Java Project Assets//Level1-InternetAssets//github.png"));
    }
}

class google extends Card {
    google()
    {
        super("google", new ImageIcon("Java Project Assets//Level1-InternetAssets//google.png"));
    }
}

class linux extends Card {
    linux()
    {
        super("linux", new ImageIcon("Java Project Assets//Level1-InternetAssets//linux.png"));
    }
}

class mozilla extends Card {
    mozilla()
    {
        super("mozilla", new ImageIcon("Java Project Assets//Level1-InternetAssets//mozilla.png"));
    }
}

class reddit extends Card {
    reddit()
    {
        super("reddit", new ImageIcon("Java Project Assets//Level1-InternetAssets//reddit.png"));
    }
}

class safari extends Card {
    safari()
    {
        super("safari", new ImageIcon("Java Project Assets//Level1-InternetAssets//safari.png"));
    }
}

class spotify extends Card {
    spotify()
    {
        super("spotify", new ImageIcon("Java Project Assets//Level1-InternetAssets//spotify.png"));
    }
}
