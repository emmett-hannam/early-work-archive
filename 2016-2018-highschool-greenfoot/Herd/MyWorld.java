import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{

    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1000, 800, 1); 
        setPaintOrder( Farmer.class );
    }
    public void mirrorRight()
    {
        GreenfootImage bg = getBackground();
        for( int x = getWidth()/2; x < getWidth(); x++ )
        {
            for( int y = 0; y < getHeight(); y++)
            {
                Color old = bg.getColorAt(x,y);
                bg.setColorAt( getWidth() - x - 1 , y ,old);
            }
        }
    }
}
