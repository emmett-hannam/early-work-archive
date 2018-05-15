import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)


public class Background extends World
{

    public Background()
    {    

        // Leave the next four lines alone
        super(1000, 800, 1, false); 
        GreenfootImage background = getBackground();
        background.setColor( new Color (79, 13, 150));
        background.fill();
        setPaintOrder( Magic8Ball.class, TriangleAnswer.class );

        
        
        //1) Use the showText method to display "Ask a Question Out Loud"
        //   at the center of the screen near the top.
        showText("\"Ask a Question Out Loud\"", getWidth()/2, 75);
        
        
        //2) Use the showText method to display "Then shake the Magic 8 Ball!"
        //   at the center of the screen near the top, below the other text.
        showText("\"Then shake the Magic 8 Ball!\"", getWidth()/2, 100);
        
        //3) Build a Magic8Ball and place it in the center of the screen
        Magic8Ball m8b = new Magic8Ball();
        addObject(m8b, getWidth()/2,getHeight()/2);
    }

}
