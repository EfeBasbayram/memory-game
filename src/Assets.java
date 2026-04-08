import java.util.*; // Checked and Done

public abstract class Assets
{
    protected List<Card> cards;

    Assets()
    {
        cards = new ArrayList<>();
        initializeCards();
        Collections.shuffle(cards);
    }

    public abstract void initializeCards();

    // Getters and Setters

    public List<Card> getCards()
    {
        return cards;
    }

    public void setCards(List<Card> cards)
    {
        this.cards = cards;
    }
}
