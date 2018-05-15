import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class PlayingCard
{
    private String suit;
    private int worth;
    public PlayingCard(int worth, String suit)
    {
        this.worth = worth;
        this.suit = suit;
    }
    public PlayingCard()
    {
        worth = (int)(Math.random()*13 + 1);
        String [] suitNames = { "Spade", "Heart", "Club", "Diamond" };
        suit = suitNames[(int)(Math.random()*4)];
    }
    public String getSuit()
    {
       return suit;
    }
    public int getWorth()
    {
        return worth;
    }
    public String getCardDescription()
    {
        return worth + " of " + suit;
    }
}

