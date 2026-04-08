import javax.swing.*; // Checked and Done

public class Card
{
    private ImageIcon icon;
    private String cardType;

    Card(String cardType, ImageIcon icon)
    {
        this.cardType = cardType;
        this.icon = icon;
    }

    public static boolean compareCards(Card cardOne , Card cardTwo) // Comparing two cards using their type
    {
        return cardOne.getCardType().compareToIgnoreCase(cardTwo.getCardType()) == 0;
    }

    // Getters and Setters

    public ImageIcon getIcon()
    {
        return icon;
    }

    public void setIcon(ImageIcon icon)
    {
        this.icon = icon;
    }

    public String getCardType()
    {
        return cardType;
    }

    public void setCardType(String cardType)
    {
        this.cardType = cardType;
    }
}
