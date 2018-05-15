import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
public class HandOfCards extends Actor
{
    private PlayingCard [] hand;
    public HandOfCards(int amt)
    {
        hand = new PlayingCard[amt];
        for(int i = 0; i < hand.length; i++)
        {
            hand[i] = new PlayingCard();
            getWorld().addObject(hand[i], getWorld().getWidth(), getWorld().getHeight());
        }
    }
}
